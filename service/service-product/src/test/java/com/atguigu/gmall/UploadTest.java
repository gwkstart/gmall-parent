package com.atguigu.gmall;

import io.minio.MinioClient;
import io.minio.PutObjectOptions;
import io.minio.errors.MinioException;

import java.io.FileInputStream;

/**
 * @author gwk
 * @create 2021 -08 -12 7:21
 */
public class UploadTest {
    public static void main(String[] args) {
        try {
            // 使用MinIO服务的URL，端口，Access key和Secret key创建一个MinioClient对象
            MinioClient minioClient = new MinioClient("http://192.168.13.208:9000",
                    "gmall-oss",
                    "gmall123");
            System.out.println("minioClient = " + minioClient);

            // 检查存储桶是否已经存在
            boolean isExist = minioClient.bucketExists("gmall");
            if(isExist) {
                System.out.println("Bucket already exists.");
            } else {
                // 创建一个名为asiatrip的存储桶，用于存储照片的zip文件。
                minioClient.makeBucket("asiatrip");
            }

            // 使用putObject上传一个文件到存储桶中。
            // String bucketName, String objectName, PutObjectOptions options, Object data

            FileInputStream fileInputStream = new FileInputStream("F:\\尚硅谷武汉校区首期班课程资料（视频代码）\\雷神ElasticSearch_MySQL_谷粒商城\\电商\\笔记\\01-基础环境搭建.md");
            PutObjectOptions options = new PutObjectOptions(fileInputStream.available(),-1);
            minioClient.putObject("gmall","01-基础环境搭建.md", fileInputStream,options);
            //System.out.println("/home/user/Photos/asiaphotos.zip is successfully uploaded as asiaphotos.zip to `asiatrip` bucket.");
       } catch(Exception e) {
            System.out.println("Error occurred: " + e);
        }
    }
}
