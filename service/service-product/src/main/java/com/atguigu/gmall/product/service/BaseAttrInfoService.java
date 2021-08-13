package com.atguigu.gmall.product.service;

import com.atguigu.gmall.model.product.BaseAttrInfo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author gwk
 * @create 2021 -08 -10 1:38
 */
public interface BaseAttrInfoService extends IService<BaseAttrInfo> {
    List<BaseAttrInfo> attrInfoList(Long category1Id, Long category2Id, Long category3Id);

    void saveInfoAndValue(BaseAttrInfo baseAttrInfo);

    void updateInfoValue(BaseAttrInfo baseAttrInfo);

    void saveOrUpdateInfoAndValue(BaseAttrInfo baseAttrInfo);

}
