package com.po.dev.config.mapper;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.po.auth.utils.SecurityUtil;
import com.po.context.auth.IdentifyMember;
import com.po.context.auth.IdentifyRepository;
import com.po.context.common.enums.LogicDeleteEnum;
import com.po.context.constant.CharacterParamConstants;
import com.po.context.thread.IdentityContext;
import org.apache.ibatis.reflection.MetaObject;

import java.util.Date;

/**
 * mybatisPlus字段自动填充配置
 */
public class MyMetaObjectHandler implements MetaObjectHandler {



    /**
     * 新增数据时自动填充
     * @param metaObject 元数据
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        IdentifyMember identifyMember = IdentityContext.get();
        // 设置创建时间
        DateTime now = DateUtil.date();
        this.setFieldValByName(CharacterParamConstants.CREATE_TIME, now,metaObject);
        // 设置更新时间
        this.setFieldValByName(CharacterParamConstants.UPDATE_TIME, now,metaObject);
        // 设置创建人id
        if(identifyMember != null && identifyMember.idAsLong() != null) this.setFieldValByName(CharacterParamConstants.CREATE_ID, identifyMember.idAsLong(),metaObject);
        // 设置更新id
        if(identifyMember != null && identifyMember.idAsLong() != null) this.setFieldValByName(CharacterParamConstants.UPDATE_ID, identifyMember.idAsLong(),metaObject);
        // 设置是否删除
        this.setFieldValByName(CharacterParamConstants.IS_DELETE, LogicDeleteEnum.NOT_DELETE.getCode(),metaObject);
    }

    /**
     * 更新数据时自动填充
     * @param metaObject 元数据
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        // 设置更新时间
        this.setFieldValByName(CharacterParamConstants.UPDATE_TIME, DateUtil.date(),metaObject);
        // 设置更新id
        IdentifyMember identifyMember = IdentityContext.get();
        if(identifyMember != null) this.setFieldValByName(CharacterParamConstants.UPDATE_ID, identifyMember.idAsLong(),metaObject);
    }
}
