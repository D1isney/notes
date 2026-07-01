package com.po.file.service.impl;

import cn.hutool.core.util.RandomUtil;
import com.po.context.constant.CharacterConstants;
import com.po.context.common.enums.FileErrorEnum;
import com.po.context.common.enums.FileTypeEnum;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.properties.LibreOfficeOfficeConfig;
import com.po.context.common.utils.AssertUtil;
import com.po.context.common.utils.ExcelToPdfUtil;
import com.po.context.common.utils.FileUtil;
import com.po.context.config.properties.file.FileProperties;
import com.po.file.domain.entity.FileStructure;
import com.po.file.repository.FileStructureRepository;
import com.po.file.service.FileConvertService;
import com.po.file.service.FileDeleteService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
import org.jodconverter.core.DocumentConverter;
import org.jodconverter.core.document.DefaultDocumentFormatRegistry;
import org.jodconverter.core.office.OfficeException;
import org.jodconverter.core.office.OfficeManager;
import org.jodconverter.local.LocalConverter;
import org.jodconverter.local.office.LocalOfficeManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class FileServiceImpl implements FileConvertService {

    @Resource
    private FileProperties fileProperties;
    @Resource
    private LibreOfficeOfficeConfig libreOfficeOfficeConfig;
    @Resource
    private FileDeleteService fileDeleteService;
    @Resource
    private FileStructureRepository fileStructureRepository;

    private final Logger log = LoggerFactory.getLogger(FileServiceImpl.class);

    /**
     * 上传任务队列
     *
     * <p>
     * 一个阻塞队列，用于存放待处理的上传任务。使用LinkedBlockingQueue来限制队列大小并提供线程安全的队列操作。
     * </p>
     */
    private final BlockingQueue<Runnable> uploadQueue = new LinkedBlockingQueue<>();

    /**
     * 上传任务执行器
     *
     * <p>
     * 一个单线程的执行器服务，用于异步处理上传队列中的任务。
     * 使用newSingleThreadExecutor()创建，保证所有任务在一个单独的线程中顺序执行。
     * </p>
     */
    private final ExecutorService uploadExecutor = Executors.newSingleThreadExecutor();

    /**
     * 办公文档管理器
     *
     * <p>
     * 一个用于管理和操作办公文档的对象，例如转换或处理Word、Excel等办公文档。
     * </p>
     */
    private OfficeManager officeManager;

    /**
     * 文件结构名称集合
     *
     * <p>
     * 一个HashSet，用于存储文件结构的名称，避免重复。
     * </p>
     */
    Set<String> fileStructureNameSet = new HashSet<>();

    /**
     * 文件路径集合
     *
     * <p>
     * 一个HashSet，用于存储文件的绝对路径，确保路径的唯一性。
     * </p>
     */
    Set<String> filePathSet = new HashSet<>();

    /**
     * 错误文件名称集合
     *
     * <p>
     * 一个HashSet，用于记录上传过程中出现错误的文件名称。
     * 这可以帮助后续的错误处理或日志记录。
     * </p>
     */
    Set<String> errorFileNameSet = new HashSet<>();

    /**
     * 不支持类型的文件名称集合
     *
     * <p>
     * 一个HashSet，用于记录上传过程中出现不支持类型的文件名称。
     * 这可以帮助后续的错误处理或日志记录。
     * </p>
     */
    Set<String> nonsupportFileNameSet = new HashSet<>();

    /**
     * 初始化方法
     *
     * <p>
     * 在Spring容器初始化完成后调用。此方法配置并启动OfficeManager，同时设置一个监控任务来定期检查OfficeManager的状态，
     * 并启动一个线程来处理上传队列中的任务。
     * </p>
     *
     * <p>
     * 注意：OfficeManager的启动可能会抛出OfficeException，该异常会被捕获并包装成运行时异常。
     * </p>
     */
    @PostConstruct
    public void init() {
        if (libreOfficeOfficeConfig.isEnable()) {
            officeManager = LocalOfficeManager.builder()
                    .install()
                    .officeHome(libreOfficeOfficeConfig.getLibreOfficeHome())
                    .portNumbers(libreOfficeOfficeConfig.getPortNumbers().stream().mapToInt(i -> i).toArray())
                    .maxTasksPerProcess(libreOfficeOfficeConfig.getMaxTasksPerProcess())
                    .taskExecutionTimeout(libreOfficeOfficeConfig.getTaskExecutionTimeout())
                    .taskQueueTimeout(libreOfficeOfficeConfig.getTaskQueueTimeout())
                    .build();
            try {
                officeManager.start();
            } catch (OfficeException e) {
                throw new RRException(ResultEnum.DOCUMENT_TOOL_START_ERROR);
            }
            monitorOfficeManager();
            uploadExecutor.submit(() -> {
                while (!Thread.currentThread().isInterrupted()) {
                    try {
                        Runnable uploadTask = uploadQueue.take();
                        try {
                            uploadTask.run();
                        } catch (Exception e) {
                            // 记录异常日志或进行其他处理
                            log.error("任务执行期间发生异常，任务被抛弃: {}", e.getMessage());
                            throw new RRException(FileErrorEnum.EXECUTE_ERROR);
                        }
                    } catch (Exception e) {
                        // 重新设置中断状态，并跳出循环
                        Thread.currentThread().interrupt();
                    }
                }
            });
        }
    }

    /**
     * 监控OfficeManager状态的方法
     *
     * <p>
     * 启动一个定时任务，每隔一分钟检查OfficeManager是否还在运行。如果不是，则尝试重新启动它。
     * </p>
     */
    private void monitorOfficeManager() {
        Executors.newScheduledThreadPool(1).scheduleAtFixedRate(() -> {
            if (!officeManager.isRunning()) {
                try {
                    officeManager.start();
                } catch (OfficeException e) {
                    throw new RRException(ResultEnum.DOCUMENT_TOOL_START_ERROR);
                }
            }
        }, 0, 1, TimeUnit.MINUTES);
    }

    /**
     * 清理资源方法
     *
     * <p>
     * 当Spring容器关闭时调用。此方法会停止OfficeManager并关闭上传任务执行器。
     * </p>
     *
     * <p>
     * 注意：OfficeManager的停止可能会抛出OfficeException，该异常会被捕获并包装成运行时异常。
     * </p>
     */
    @PreDestroy
    public void shutdown() {
        uploadExecutor.shutdown();
        try {
            officeManager.stop();
        } catch (OfficeException e) {
            throw new RRException(ResultEnum.DOCUMENT_TOOL_SHUTDOWN_ERROR);
        }
    }

    /**
     * 确保OfficeManager正在运行
     *
     * <p>
     * 如果OfficeManager没有运行，则尝试启动它。
     * 如果启动失败，将会抛出运行时异常。
     * </p>
     */
    private void ensureOfficeManagerIsRunning() {
        if (!officeManager.isRunning()) {
            try {
                officeManager.start();
            } catch (OfficeException e) {
                throw new RRException(ResultEnum.DOCUMENT_TOOL_START_ERROR);
            }
        }
    }

    @Override
    public void convertFileToPDFAndUpload(Long userId, MultipartFile file) {
        File toFile = FileUtil.convertMultipartFileToFile(file);
        String fileSuffix = FileUtil.getFileSuffix(Objects.requireNonNull(file.getOriginalFilename()));
        String outPath = fileProperties.getUploadPath() + CharacterConstants.SLASH + RandomUtil.randomString(12) + CharacterConstants.POINT + FileTypeEnum.PDF.getType();
        if (Objects.equals(FileTypeEnum.XLS.getType(), fileSuffix) || Objects.equals(FileTypeEnum.XLSX.getType(), fileSuffix)) {
            try {
                convertExcelToPdf(Files.newInputStream(toFile.toPath()), toFile.getName(), fileSuffix, outPath);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            executeConvertFile(toFile, outPath, fileSuffix);
        }
        // todo 保存文件数据关系
        //saveFileData();
    }

    /**
     * 文件转换成PDF并上传,并保存结构关系
     *
     * @param userId          用户id
     * @param fileStructureId 文件结构id
     * @param file            文件
     */
    @Override
    public void convertFileToPDFAndUploadWithFileStructure(Long userId, Long fileStructureId, MultipartFile file) {
        FileStructure fileStructure = fileStructureRepository.getById(fileStructureId);
        AssertUtil.isNull(fileStructure, ResultEnum.DATA_NOT_EXIST);
        convertFileToPDFAndUpload(userId, file);
        // todo 保存文件数据关系
        //saveFileData();
    }

    /**
     * 转换Excel文件为PDF
     *
     * <p>
     * 将输入流中的Excel文件转换为PDF，并保存到指定的路径
     * 如果转换过程中出现任何异常，则删除已上传的文件
     * </p>
     *
     * @param inputStream Excel文件的输入流
     * @param fileName    文件的原始名称
     * @param suffix      文件的后缀名
     * @param uploadPath  父目录的名称
     * @throws RuntimeException 如果转换过程中发生异常
     */
    private void convertExcelToPdf(InputStream inputStream, String fileName, String suffix, String uploadPath) {
        errorFileNameSet.add(fileName);
        filePathSet.add(uploadPath);
        try {
            ExcelToPdfUtil excelToPdfUtil = new ExcelToPdfUtil();
            String excelSuffix = CharacterConstants.POINT + suffix;
            excelToPdfUtil.excelToPdf(
                    inputStream,
                    Files.newOutputStream(Paths.get(uploadPath)),
                    excelSuffix, null);
        } catch (Exception e) {
            e.printStackTrace();
            List<Path> pathList = filePathSet.stream().map(Paths::get).collect(Collectors.toList());
            fileDeleteService.deleteLocalFiles(pathList);
            errorFileNameSet.clear();
            throw new RuntimeException();
        }
    }

    /**
     * 执行文件转换
     *
     * <p>
     * 将给定的文件转换为PDF格式，并保存到指定的路径。
     * 如果转换过程中发生任何异常，将会删除已上传的文件，并通知用户转换失败。
     * </p>
     *
     * @param inputFile 输入文件
     * @param outPath   输出文件的路径
     * @param suffix    文件的后缀名
     */
    public void executeConvertFile(File inputFile, String outPath, String suffix) {
        filePathSet.add(outPath);
        ensureOfficeManagerIsRunning();
        InputStream inputStream = null;
        OutputStream outputStream = null;
        try {
            File outputFile = new File(outPath);
            if (outputFile.exists()) {
                fileDeleteService.deleteLocalFile(outputFile.toPath());
            }
            inputStream = Files.newInputStream(Paths.get(inputFile.getPath()));
            outputStream = Files.newOutputStream(Paths.get(outputFile.getPath()));
            DocumentConverter converter = LocalConverter.builder()
                    .officeManager(officeManager)
                    .build();
            converter.convert(inputStream)
                    .as(suffix.compareToIgnoreCase(DefaultDocumentFormatRegistry.DOC.getExtension()) == 0 ? DefaultDocumentFormatRegistry.DOC : DefaultDocumentFormatRegistry.DOCX)
                    .to(outputStream)
                    .as(DefaultDocumentFormatRegistry.PDF)
                    .execute();
        } catch (Exception e) {
            errorFileNameSet.add(inputFile.getName());
            List<Path> pathList = filePathSet.stream().map(Paths::get).collect(Collectors.toList());
            fileDeleteService.deleteLocalFiles(pathList);
            errorFileNameSet.clear();
            throw new RuntimeException();
        } finally {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (IOException ignored) {
            }
        }
    }
}