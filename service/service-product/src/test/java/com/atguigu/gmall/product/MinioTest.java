package com.atguigu.gmall.product;

import com.atguigu.gmall.product.component.MinioService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.io.FileInputStream;

/**
 * @author gwk
 * @create 2021 -08 -12 22:56
 */
@SpringBootTest
public class MinioTest {
    @Autowired
    MinioService minioService;
    @DisplayName("测试上传")
    @Test
    void upload() throws Exception{
        FileInputStream fileInputStream = new FileInputStream("F:\\尚硅谷武汉校区首期班课程资料（视频代码）\\雷神ElasticSearch_MySQL_谷粒商城\\电商\\笔记\\02-项目环境搭建.md");
        String upload = minioService.upload(fileInputStream, null, "02-项目环境搭建.md");
        System.out.println("upload"+upload);
    }
}
