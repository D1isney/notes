package com.po.context.file;

import com.po.context.common.utils.AssertUtil;

public interface FilePersistRepository<T> {

    /**
     * 获得路径
     * @param filePersist
     * @return
     */
    String getPath(FilePersist<T> filePersist);

    /**
     * 获得结果
     * @param filePersist
     * @return
     */
    T get(FilePersist<T> filePersist);

    /**
     * 保存
     * @param filePersist
     * @return
     */
    boolean persist(FilePersist<T> filePersist);

    /**
     * 是否存在
     * @param filePersist
     * @return
     */
    boolean exists(FilePersist<T> filePersist);

    /**
     * 删除
     * @param filePersist
     * @return
     */
    boolean delete(FilePersist<T> filePersist);

    default String persistAndGetPath(FilePersist<T> filePersist) {
        String path = getPath(filePersist);
        boolean b = persist(filePersist);
        AssertUtil.isFalse(b,"file persist path fail!");
        return path;
    }

}
