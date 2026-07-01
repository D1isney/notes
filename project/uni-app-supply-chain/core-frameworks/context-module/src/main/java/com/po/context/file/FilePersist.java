package com.po.context.file;

import com.po.context.constant.CharacterConstants;
import com.po.context.common.utils.DateTimeUtil;
import com.po.context.constant.FileConstant;

import java.util.Date;

public interface FilePersist<T> {

    /**
     * 文件唯一标识符.文件名
     * @return
     */
    String identify();

    /**
     * 文件内容
     * @return
     */
    T result();

    /**
     * 保存时间
     * @return
     */
    default Date persistTime(){
        return DateTimeUtil.now();
    }

    /**
     * 保存的路径前缀
     * @return
     */
    default String persistPrefix(){
        return FileConstant.CUR_DIR_PATH + CharacterConstants.SLASH + "result";
    }

    /**
     * 保存的后缀文件的后缀
     * @return
     */
    default String persistSuffix(){
        return CharacterConstants.EMPTY;
    }


}
