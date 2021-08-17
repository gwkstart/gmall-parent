package com.atguigu.gmall.product.mapper;

import com.atguigu.gmall.model.product.SkuInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author gwk
 * @create 2021 -08 -17 10:33
 */
public interface SkuInfoMapper extends BaseMapper<SkuInfo> {

    void updateSkuSaleStatus(@Param("skuId") long skuId,
                             @Param("status") int status);
}
