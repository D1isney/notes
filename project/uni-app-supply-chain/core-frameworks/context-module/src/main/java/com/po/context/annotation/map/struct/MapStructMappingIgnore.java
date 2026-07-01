package com.po.context.annotation.map.struct;

import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.CLASS)
@Mappings(value = {
        @Mapping(target = "createId", ignore = true),
        @Mapping(target = "updateId", ignore = true),
        @Mapping(target = "createTime", ignore = true),
        @Mapping(target = "updateTime", ignore = true),
        @Mapping(target = "isDelete", ignore = true)
})
public @interface MapStructMappingIgnore {}