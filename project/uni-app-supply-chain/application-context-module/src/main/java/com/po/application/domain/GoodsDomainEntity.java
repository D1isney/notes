package com.po.application.domain;

import com.po.domain.entity.Goods;
import com.po.application.model.GoodsDomain;
import com.po.server.business.repository.GoodsRepository;


/**
 *  领域类
 */
public class GoodsDomainEntity implements GoodsDomain {

    private final Goods goods;

    private GoodsRepository goodsRepository;

    public GoodsDomainEntity(Goods goods,GoodsRepository goodsRepository){
        this.goods = goods;
        this.goodsRepository = goodsRepository;
    }


    @Override
    public Goods getPrincipal() {
        return goods;
    }

    @Override
    public void verifyDataIntegrity(Goods goods) {

    }

    @Override
    public boolean persist() {
        return false;
    }

    @Override
    public boolean isUnique() {
        return false;
    }

}