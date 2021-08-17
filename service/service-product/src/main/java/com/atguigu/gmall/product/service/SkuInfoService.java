package com.atguigu.gmall.product.service;

import com.atguigu.gmall.model.product.SkuInfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author gwk
 * @create 2021 -08 -17 10:32
 */
public interface SkuInfoService extends IService<SkuInfo> {
    boolean bigSaveSkuInfo(SkuInfo skuInfo);

    boolean onSale(long skuId);

    boolean cancelSale(long skuId);

}
