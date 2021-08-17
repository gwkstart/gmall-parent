package com.atguigu.gmall.product.controller;

import com.atguigu.gmall.common.result.Result;
import com.atguigu.gmall.model.product.BaseSaleAttr;
import com.atguigu.gmall.product.service.BaseSaleAttrInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author gwk
 * @create 2021 -08 -14 14:42
 */
@RequestMapping("/admin/product")
@RestController
public class BaseSaleAttrController {
    /**
     * 查询所有的销售属性名
     */
    @Autowired
    BaseSaleAttrInfoService baseSaleAttrInfoService;

    @GetMapping("/baseSaleAttrList")
    public Result<List<BaseSaleAttr>> baseSaleAttrList(){
        List<BaseSaleAttr> list = baseSaleAttrInfoService.list();
        return Result.ok(list);
    }
}
