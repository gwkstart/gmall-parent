package com.atguigu.gmall.product.service.impl;

import com.atguigu.gmall.model.product.SkuAttrValue;
import com.atguigu.gmall.model.product.SkuImage;
import com.atguigu.gmall.model.product.SkuInfo;
import com.atguigu.gmall.model.product.SkuSaleAttrValue;
import com.atguigu.gmall.product.mapper.SkuAttrValueMapper;
import com.atguigu.gmall.product.mapper.SkuImageMapper;
import com.atguigu.gmall.product.mapper.SkuInfoMapper;
import com.atguigu.gmall.product.mapper.SkuSaleAttrValueMapper;
import com.atguigu.gmall.product.service.SkuInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * @author gwk
 * @create 2021 -08 -17 10:38
 */
@Service
public class SkuInfoServiceImpl extends ServiceImpl<SkuInfoMapper, SkuInfo> implements SkuInfoService {
    @Autowired
    SkuInfoMapper skuInfoMapper;
    @Autowired
    SkuImageMapper skuImageMapper;
    @Autowired
    SkuAttrValueMapper skuAttrValueMapper;
    @Autowired
    SkuSaleAttrValueMapper skuSaleAttrValueMapper;
    @Transactional
    @Override
    public boolean bigSaveSkuInfo(SkuInfo skuInfo) {
        // 保存sku信息
        int insert = skuInfoMapper.insert(skuInfo);
        Long skuId = skuInfo.getId();
        // 保存sku图片信息          spu_image
        List<SkuImage> skuImageList = skuInfo.getSkuImageList();
        if (!CollectionUtils.isEmpty(skuImageList)){
            for (SkuImage skuImage : skuImageList) {
                skuImage.setSkuId(skuId);
                skuImageMapper.insert(skuImage);
            }
        }
        // 保存sku平台对应的所有值       sku_attr_value
        //                     sku_id      attr_id    value_id
        List<SkuAttrValue> skuAttrValueList = skuInfo.getSkuAttrValueList();
        if (!CollectionUtils.isEmpty(skuAttrValueList)){
            for (SkuAttrValue skuAttrValue : skuAttrValueList) {
                skuAttrValue.setSkuId(skuId);
                skuAttrValueMapper.insert(skuAttrValue);
            }
        }

        // 保存Sku销售属性以及值信息   sku_sale_attr_value
        // sku_id      spu_id      sale_attr_value_id(来源于spu_sale_attr_value的id)
        /**
         * saleAttrValueId: "127",  spu_sale_attr_value的id
         * 	saleAttrValueName: "冰岛幻境",
         * 	baseSaleAttrId: "1", (来源于base_sale_attr的id)
         * 	saleAttrName: "选择颜色"
         */
        List<SkuSaleAttrValue> skuSaleAttrValueList = skuInfo.getSkuSaleAttrValueList();
        if (!CollectionUtils.isEmpty(skuSaleAttrValueList)){
            for (SkuSaleAttrValue skuSaleAttrValue : skuSaleAttrValueList) {
                skuSaleAttrValue.setSpuId(skuInfo.getSpuId());
                skuSaleAttrValue.setSkuId(skuId);
                skuSaleAttrValueMapper.insert(skuSaleAttrValue);
            }
        }

        return true;
    }

    @Override
    public boolean onSale(long skuId) {
        //上架修改数据库
        skuInfoMapper.updateSkuSaleStatus(skuId,1);

        //TODO 把商品添加到搜索引擎
        return true;
    }

    @Override
    public boolean cancelSale(long skuId) {
        //下架修改数据库
        skuInfoMapper.updateSkuSaleStatus(skuId,0);

        //TODO 把商品从搜索引擎移除
        return true;
    }
}
