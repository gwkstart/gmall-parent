package com.atguigu.gmall.product.service;

import com.atguigu.gmall.model.product.SpuInfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author gwk
 * @create 2021 -08 -14 11:20
 */
public interface SpuInfoService extends IService<SpuInfo> {
    boolean bigSaveSpuInfo(SpuInfo spuInfo);
}
