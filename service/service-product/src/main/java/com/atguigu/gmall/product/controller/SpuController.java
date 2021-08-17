package com.atguigu.gmall.product.controller;

import com.atguigu.gmall.common.result.Result;
import com.atguigu.gmall.model.product.SpuImage;
import com.atguigu.gmall.model.product.SpuInfo;
import com.atguigu.gmall.model.product.SpuSaleAttr;
import com.atguigu.gmall.product.service.SpuImageService;
import com.atguigu.gmall.product.service.SpuInfoService;
import com.atguigu.gmall.product.service.SpuSaleAttrService;
import com.atguigu.gmall.product.service.SpuSaleAttrValueService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.google.common.io.LittleEndianDataInputStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author gwk
 * @create 2021 -08 -14 10:40
 */
@RestController
@RequestMapping("/admin/product")
public class SpuController {

    @Autowired
    SpuInfoService spuInfoService;

    @Autowired
    SpuImageService spuImageService;

    @Autowired
    SpuSaleAttrService spuSaleAttrService;

    @Autowired
    SpuSaleAttrValueService spuSaleAttrValueService;

    @GetMapping("/{page}/{limit}")
    public Result<Page<SpuInfo>> spuInfoPageList(@RequestParam("category3Id") Long category3Id,
                                  @PathVariable("page") Long page,
                                  @PathVariable("limit") Long limit){
        Page<SpuInfo> page1 = new Page<SpuInfo>(page,limit);
        QueryWrapper<SpuInfo> wrapper = new QueryWrapper<>();
        wrapper.eq("category3_id",category3Id);
        Page<SpuInfo> page2 = spuInfoService.page(page1, wrapper);
        return Result.ok(page2);
    }
    /**
     * 保存SPU
     * 1、spu_info
     * 2、spu_image ： spu把后来所有sku要用的图片全部上传好，录入sku的时候sku自己选
     * 3、spu_sale_attr、spu_sale_attr_value
     *  先操作spu_sale_attr，保存以下值
     *      "baseSaleAttrId":"1",
     *      "saleAttrName":"选择颜色",
     *  再操作spu_sale_attr_value
     *      spuSaleAttrValueList:[
     *          {
     *              "baseSaleAttrId":"1",
     *              "saleAttrValueName":"黑色"
     *              }
     *      ]
     *   注意：spu_sale_attr、spu_sale_attr_value有冗余存储项，
     *   需要提前设置好值
     *  http://api.gmall.com/admin/product/saveSpuInfo
     */
    @PostMapping("/saveSpuInfo")
    public Result saveSpuInfo(@RequestBody SpuInfo spuInfo){
        boolean b = spuInfoService.bigSaveSpuInfo(spuInfo);
        return Result.ok();
    }

    /**
     * 查询spu对应的图片列表
     */
    @GetMapping("/spuImageList/{spuId}")
    public Result<List<SpuImage>> spuImageList(@PathVariable ("spuId") Long spuId){
        QueryWrapper<SpuImage> wrapper = new QueryWrapper<>();
        wrapper.eq("spu_id",spuId);
        List<SpuImage> list = spuImageService.list(wrapper);
        return Result.ok(list);
    }
    /**
     * 根据spuId获取商品销售属性列表
     *      每一组销售属性的组合，应该对用一个SKU
     */
    @GetMapping("/spuSaleAttrList/{spuId}")
    public Result spuSaleAttrList(@PathVariable("spuId") Long spuId){
        List<SpuSaleAttr> spuSaleAttrs=spuSaleAttrService.getSpuAttrAndValue(spuId);
        return Result.ok(spuSaleAttrs);
    }



}
