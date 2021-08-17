package com.atguigu.gmall.product.controller;

import com.atguigu.gmall.common.result.Result;
import com.atguigu.gmall.model.product.SkuInfo;
import com.atguigu.gmall.product.service.SkuInfoService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author gwk
 * @create 2021 -08 -17 8:48
 */
@Slf4j
@RestController
@RequestMapping("/admin/product")
public class skuInfoController {
    @Autowired
    SkuInfoService skuInfoService;
    /**
     *      *  SPU：录入SPU，平台属性暂时没有参与，录入SKU的时候会有展示.
     *      *  SKU的录入：
     *      *      1、sku的详情：sku_info
     *      *      2、sku的图片：sku_image
     *      *         内容来自spu_image的一部分
     *      *      3、sku的属性
     *      *          3.1）、sku平台属性 : 来源于 base_attr_info  base_attr_value  sku_info
     *      *                 被记录在 sku_attr_value（他是base_attr_info  base_attr_value  sku_info的中间表）   价格： 0-499
     *      *          3.2）、sku销售属性 ：来源于 spu_sale_attr_value
     *      *                 被记录在 sku_sale_attr_value （他是 sku_info spu_sale_attr_value的中间表）
     */
    //http://api.gmall.com/admin/product/saveSkuInfo
    @PostMapping("/saveSkuInfo")
    public Result saveSkuInfo(@RequestBody SkuInfo skuInfo){
        log.info("sku保存信息：{}",skuInfo);
       boolean b = skuInfoService.bigSaveSkuInfo(skuInfo);
       return Result.ok();
    }
    //http://api.gmall.com/admin/product/list/{page}/{limit}

    /**
     * sku列表查询
     * @param page
     * @param limit
     * @return
     */
    @GetMapping("/list/{page}/{limit}")
    public Result<Page<SkuInfo>> listSkuInfo(@PathVariable("page") Long page,
                                             @PathVariable("limit")Long limit){
        Page<SkuInfo> infoPage = new Page<SkuInfo>(page,limit);
        Page<SkuInfo> skuInfoPage = skuInfoService.page(infoPage);
        return Result.ok(skuInfoPage);
    }

    @GetMapping("/onSale/{skuId}")
    public Result onSale(@PathVariable("skuId")long skuId){

        boolean b = skuInfoService.onSale(skuId);
        return Result.ok();
    }
    @GetMapping("/cancelSale/{skuId}")
    public Result cancelSale(@PathVariable("skuId")long skuId){
        boolean b = skuInfoService.cancelSale(skuId);
        return Result.ok();
    }
}
