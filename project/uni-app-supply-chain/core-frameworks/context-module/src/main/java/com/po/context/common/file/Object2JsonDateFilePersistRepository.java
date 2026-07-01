package com.po.context.common.file;

import com.po.context.common.utils.FastJsonUtils;
import com.po.context.file.FilePersist;
import com.po.context.file.FilePersistRepository;

import java.util.Date;

public class Object2JsonDateFilePersistRepository<T> implements FilePersistRepository<T> {

    private final StringDateFilePersistRepository stringDateFilePersistRepository;

    private final Class<T> clazz;

    public Object2JsonDateFilePersistRepository(Class<T> clazz) {
        this(new StringDateFilePersistRepository(), clazz);
    }

    public Object2JsonDateFilePersistRepository(StringDateFilePersistRepository filePersistRepository, Class<T> clazz) {
        super();
        this.stringDateFilePersistRepository = filePersistRepository;
        this.clazz = clazz;
    }

    @Override
    public String getPath(FilePersist<T> filePersist) {
        FilePersist<String> stringFilePersist = toStringFilePersist(filePersist);
        return stringDateFilePersistRepository.getPath(stringFilePersist);
    }

    @Override
    public T get(FilePersist<T> filePersist) {
        FilePersist<String> stringFilePersist = toStringFilePersist(filePersist);
        String data = stringDateFilePersistRepository.get(stringFilePersist);
        return convert(data);
    }

    @Override
    public boolean persist(FilePersist<T> filePersist) {
        FilePersist<String> stringFilePersist = toStringFilePersist(filePersist);
        return stringDateFilePersistRepository.persist(stringFilePersist);
    }

    @Override
    public boolean exists(FilePersist<T> filePersist) {
        FilePersist<String> stringFilePersist = toStringFilePersist(filePersist);
        return stringDateFilePersistRepository.exists(stringFilePersist);
    }

    @Override
    public boolean delete(FilePersist<T> filePersist) {
        FilePersist<String> stringFilePersist = toStringFilePersist(filePersist);
        return stringDateFilePersistRepository.delete(stringFilePersist);
    }

    protected T convert(String json){
        return FastJsonUtils.toBean(json, clazz);
    }

    protected FilePersist<String> toStringFilePersist(FilePersist<T> filePersist) {
        return new FilePersist<>() {
            @Override
            public String identify() {
                return filePersist.identify();
            }

            @Override
            public String result() {
                return FastJsonUtils.convertToJson(filePersist.result());
            }

            @Override
            public Date persistTime() {
                return filePersist.persistTime();
            }

            @Override
            public String persistPrefix() {
                return filePersist.persistPrefix();
            }

            @Override
            public String persistSuffix() {
                return filePersist.persistSuffix();
            }
        };
    }



}
