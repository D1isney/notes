package com.po.application.domain;

import com.po.domain.entity.Classification;
import com.po.application.model.ClassificationDomain;
import com.po.server.business.repository.ClassificationRepository;


/**
 *  领域类
 */
public class ClassificationDomainEntity implements ClassificationDomain {

    private final Classification classification;

    private ClassificationRepository classificationRepository;

    public ClassificationDomainEntity(Classification classification,ClassificationRepository classificationRepository){
        this.classification = classification;
        this.classificationRepository = classificationRepository;
    }


    @Override
    public Classification getPrincipal() {
        return classification;
    }

    @Override
    public void verifyDataIntegrity(Classification classification) {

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