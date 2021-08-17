package com.atguigu.gmall.product.service.impl;

import com.atguigu.gmall.model.product.SpuImage;
import com.atguigu.gmall.model.product.SpuInfo;
import com.atguigu.gmall.model.product.SpuSaleAttr;
import com.atguigu.gmall.model.product.SpuSaleAttrValue;
import com.atguigu.gmall.product.mapper.SpuImageMapper;
import com.atguigu.gmall.product.mapper.SpuInfoMapper;
import com.atguigu.gmall.product.mapper.SpuSaleAttrMapper;
import com.atguigu.gmall.product.mapper.SpuSaleAttrValueMapper;
import com.atguigu.gmall.product.service.SpuInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sun.xml.internal.bind.v2.TODO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * @author gwk
 * @create 2021 -08 -14 11:21
 */
@Service
public class SpuInfoServiceImpl extends ServiceImpl<SpuInfoMapper, SpuInfo> implements SpuInfoService {
    @Autowired
    SpuInfoMapper spuInfoMapper;

    @Autowired
    SpuSaleAttrMapper spuSaleAttrMapper;

    @Autowired
    SpuImageMapper spuImageMapper;

    @Autowired
    SpuSaleAttrValueMapper spuSaleAttrValueMapper;
    //TODO 前端提交三级分类id的bug
    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean bigSaveSpuInfo(SpuInfo spuInfo) {

        //1.保存spu_info
        spuInfoMapper.insert(spuInfo);
        Long id = spuInfo.getId();

        //2.保存spu_image
        List<SpuImage> spuImageList = spuInfo.getSpuImageList();
        if (!CollectionUtils.isEmpty(spuImageList)) {
            for (SpuImage spuImage : spuImageList) {
                spuImage.setSpuId(id);
                spuImageMapper.insert(spuImage);
            }
        }


                //3.保存spu_sale_attr
                List<SpuSaleAttr> spuSaleAttrList = spuInfo.getSpuSaleAttrList();
                if (!CollectionUtils.isEmpty(spuSaleAttrList)) {
                    for (SpuSaleAttr spuSaleAttr : spuSaleAttrList) {
                        spuSaleAttr.setSpuId(id);
                        spuSaleAttrMapper.insert(spuSaleAttr);

                        //4.保存spu_sale_attr_value
                        List<SpuSaleAttrValue> spuSaleAttrValueList = spuSaleAttr.getSpuSaleAttrValueList();
                        if (!CollectionUtils.isEmpty(spuSaleAttrValueList)) {
                            for (SpuSaleAttrValue spuSaleAttrValue : spuSaleAttrValueList) {
                                spuSaleAttrValue.setSpuId(id);
                                spuSaleAttrValue.setSaleAttrName(spuSaleAttr.getSaleAttrName());
                                spuSaleAttrValueMapper.insert(spuSaleAttrValue);
                            }
                        }
                    }
                }
        return id>0;
    }
}

