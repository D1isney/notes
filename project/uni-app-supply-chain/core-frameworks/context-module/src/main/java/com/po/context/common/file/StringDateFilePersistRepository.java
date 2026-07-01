package com.po.context.common.file;

import cn.hutool.core.date.DateUtil;
import com.po.context.constant.CharacterConstants;
import com.po.context.constant.DateConstant;
import com.po.context.common.utils.FileUtil;
import com.po.context.file.FilePersist;
import com.po.context.file.FilePersistRepository;

import java.util.Date;
import java.util.Objects;

public class StringDateFilePersistRepository implements FilePersistRepository<String> {

    @Override
    public String getPath(FilePersist<String> filePersist) {
        String suffix = filePersist.persistSuffix();
        if(Objects.nonNull(suffix) && !suffix.startsWith(CharacterConstants.POINT) && !suffix.isBlank()){
            suffix = CharacterConstants.POINT + suffix;
        }
        String fileName = filePersist.identify() + suffix;
        Date date = Objects.nonNull(filePersist.persistTime()) ? filePersist.persistTime() : DateUtil.date();
        String format = DateUtil.format(date, DateConstant.DATE_PATH) + CharacterConstants.SYS_DIAGONAL;
        return  format + fileName;
    }

    @Override
    public String get(FilePersist<String> filePersist) {
        String path = getPath0(filePersist);
        return FileUtil.readString(path);
    }

    @Override
    public boolean persist(FilePersist<String> filePersist) {
        String path = getPath0(filePersist);
        FileUtil.writerString2File(path, filePersist.result());
        return true;
    }

    @Override
    public boolean exists(FilePersist<String> filePersist) {
        String path = getPath0(filePersist);
        return FileUtil.exists(path);
    }

    @Override
    public boolean delete(FilePersist<String> filePersist) {
        String path = getPath0(filePersist);
        return FileUtil.delete(path);
    }

    private String getPath0(FilePersist<String> filePersist) {
        String path = getPath(filePersist);
        String prefix = filePersist.persistPrefix();
        if(Objects.isNull(prefix)) {
            prefix = CharacterConstants.EMPTY;
        }else {
            if(!prefix.endsWith(CharacterConstants.DIAGONAL) && !prefix.endsWith(CharacterConstants.SYS_DIAGONAL)){
                prefix += CharacterConstants.DIAGONAL;
            }
        }
        path = prefix + path;
        return path;
    }

}
