package com.atguigu.gmall.product.service;

import com.atguigu.gmall.model.product.SpuSaleAttr;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author gwk
 * @create 2021 -08 -15 23:31
 */
public interface SpuSaleAttrService extends IService<SpuSaleAttr> {
    List<SpuSaleAttr> getSpuAttrAndValue(Long spuId);
}
