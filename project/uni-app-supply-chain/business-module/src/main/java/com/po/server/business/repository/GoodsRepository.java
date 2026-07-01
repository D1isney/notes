package com.po.server.business.repository;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.server.business.repository.mapper.GoodsMapper;
import com.po.domain.entity.Goods;
import com.po.domain.query.GoodsQueryDTO;
import com.po.domain.form.GoodsFormDTO;
import com.po.domain.vo.GoodsJoinVO;
import com.po.context.strategy.code.CodeGeneratorStrategy;
import com.po.server.business.handler.code.GoodsCodeGeneratorStrategy;
import com.po.context.repository.service.IBaseServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Repository;
import com.po.context.constant.NumberConstant;
import cn.hutool.core.collection.CollUtil;
import java.util.Objects;
import java.util.List;


/**
 *  服务实现类
 */
@Repository
public class GoodsRepository extends IBaseServiceImpl<GoodsMapper,Goods,GoodsJoinVO> {

    @Resource
    private GoodsCodeGeneratorStrategy goodsCodeGenerator;

    /**
     * 获取符合条件的分页数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 分页结果，包含符合条件的数据列表
     */
    public Page<Goods> getCommonPageList(GoodsQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        return where(lambdaQuery(),dto).page(dto.iPage());
    }

    /**
     * 检查是否唯一。
     *
     * @param dto 数据传输对象
     * @return 如果已存在，则返回大于0的计数；如果不存在，则返回0
     */
    public Long checkDataUnique(GoodsFormDTO dto) {
        // todo 根据业务补充需要唯一限制的条件
        return lambdaQuery().ne(Objects.nonNull(dto.getId()),Goods::getId, dto.getId()).count();
    }

    /**
     * 获取符合条件的所有数据列表。
     * @param dto 包含查询条件的数据传输对象
     * @return 所有符合条件的数据列表
     */
    public List<Goods> limitList(GoodsQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        LambdaQueryChainWrapper<Goods> where = where(lambdaQuery(),dto);
        if(dto.getPage() > NumberConstant.ZERO_INTEGER && dto.getLimit() > NumberConstant.ZERO_INTEGER){
            return where.page(dto.iPage()).getRecords();
        }
        return where.list();
    }

    public LambdaQueryChainWrapper<Goods> where(LambdaQueryChainWrapper<Goods> lambdaQuery,GoodsQueryDTO dto){
        return lambdaQuery.eq(Objects.nonNull(dto.getId()),Goods::getId,dto.getId())
                            .eq(Objects.nonNull(dto.getCreateId()),Goods::getCreateId,dto.getCreateId())
                            .eq(Objects.nonNull(dto.getUpdateId()),Goods::getUpdateId,dto.getUpdateId())
                            .in(CollUtil.isNotEmpty(dto.getIds()),Goods::getId,dto.getIds())
                            .orderByDesc(Goods::getId);
    }

    public boolean delete(GoodsQueryDTO dto){
        return lambdaUpdate()
                .eq(Objects.nonNull(dto.getId()),Goods::getId,dto.getId())
                .in(CollUtil.isNotEmpty(dto.getIds()),Goods::getId,dto.getIds())
                .remove();
    }

    @Override
    public CodeGeneratorStrategy codeGeneratorStrategy(){
        return goodsCodeGenerator;
    }



}