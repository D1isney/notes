package com.po.context.common.utils;

import cn.hutool.core.util.StrUtil;
import com.po.context.constant.CharacterConstants;
import com.po.context.constant.FileConstant;
import com.po.context.common.enums.FileErrorEnum;
import com.po.context.common.exception.RRException;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FileUtil {

    /**
     * 获取文件后缀
     *
     * @param fileName 文件名
     * @return 文件后缀
     */
    public static String getFileSuffix(String fileName) {
        return fileName.substring(fileName.lastIndexOf(".") + 1);
    }

        /**
     * 修改文件扩展名
     *
     * <p>
     * 根据提供的新扩展名修改文件名。此方法会移除文件名中的旧扩展名，并添加新的扩展名。
     * </p>
     *
     * @param fileName     原始文件名
     * @param newExtension 新的扩展名
     * @return 修改后的文件名
     */
    public static String changeFileExtension(String fileName, String newExtension) {
        // 获取文件名（不包含后缀）
        String fileNameWithoutExtension = fileName.replaceFirst("[.][^.]+$", "");
        // 修改后的文件名
        return fileNameWithoutExtension + "." + newExtension;
    }

    /**
     * 保存临时文件
     *
     * <p>
     * 将MultipartFile保存为本地临时文件，并返回其路径。
     * 如果文件名为空或保存过程失败，将抛出RRException。
     * </p>
     *
     * @param multipartFile 上传的文件
     * @return 临时文件的路径
     * @throws RRException 如果文件名为空或保存失败
     */
    private String saveTempFile(MultipartFile multipartFile) {
        try {
            String fileName = multipartFile.getOriginalFilename();
            if (StrUtil.isBlank(fileName)) {
                throw new RRException("文件名不能为空");
            }
            String tempFilePath = FileConstant.TEMP_DIR_PATH + CharacterConstants.SLASH + fileName;
            File tempFile = new File(tempFilePath);
            multipartFile.transferTo(tempFile);
            return tempFilePath;
        } catch (IOException e) {
            throw new RRException("保存临时文件失败");
        }
    }

    /**
     * 将MultipartFile转换为File
     * @param multipartFile 要转换的MultipartFile对象
     * @return 转换后的File对象
     */
   public static File convertMultipartFileToFile(MultipartFile multipartFile){
        // 检查文件是否为空
        if (multipartFile.isEmpty()) {
            throw new RRException(FileErrorEnum.FILE_NOT_NULL);
        }
       try {
           // 创建一个临时文件，可以指定文件前缀和后缀
           File file = File.createTempFile(Objects.requireNonNull(multipartFile.getOriginalFilename()), null);
           // 确保删除临时文件
           file.deleteOnExit();
           // 将MultipartFile的内容写入文件
           try (OutputStream os = new FileOutputStream(file)) {
               os.write(multipartFile.getBytes());
           }
           return file;
       } catch (IOException e) {
           throw new RRException(FileErrorEnum.CONVERT_FAIL);
       }
   }

    /**
     *
     * 将一个字符串保存到对应的文件中
     * @param data 字符串数据
     * @param path 对应的路径
     * @throws IOException
     */
    public static void writerString2File(String path,String data) {
        File file = new File(path);
        if(!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        try (FileOutputStream out = new FileOutputStream(file);BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(out,"UTF-8"));){
            bufferedWriter.write(data);
            bufferedWriter.flush();
        }catch (IOException e) {
            e.printStackTrace();
            throw new RRException(FileErrorEnum.CONVERT_FAIL);
        }
    }

    /**
     * 从路径中读取到对应的字符串
     * @param path
     * @return
     * @throws IOException
     */
    public static String readString(String path) {
        String temp = null;
        File file = new File(path);
        StringBuilder stringBuilder = new StringBuilder();
        try ( BufferedReader in = new BufferedReader(new InputStreamReader(new FileInputStream(file),"UTF-8"));){
            while ((temp = in.readLine()) != null){
                stringBuilder.append(temp);
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RRException(FileErrorEnum.READ_FAIL);
        }
        String r = stringBuilder.toString();
        if(CharacterConstants.NULL_STR.equalsIgnoreCase(r)){
            return null;
        }
        return r;
    }

    /**
     * 从路径中读取多行的数据
     * @param path
     * @return
     * @throws IOException
     */
    public static List<String> readLines(String path) {
        String temp = null;
        File file = new File(path);
        List<String> lines = new ArrayList<>();
        try (BufferedReader in = new BufferedReader(new InputStreamReader(new FileInputStream(file),"UTF-8"));){
            while ((temp = in.readLine()) != null){
                lines.add(temp);
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RRException(FileErrorEnum.READ_FAIL);
        }
        return lines;
    }

    public static boolean exists(String path) {
        File file = new File(path);
        return file.exists();
    }

    public static boolean delete(File file) {
        return file.delete();
    }

    public static boolean delete(String path) {
        File file = new File(path);
        return delete(file);
    }


}
