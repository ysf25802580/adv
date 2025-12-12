package com.example.adw.service.impl;

import com.aliyun.oss.OSS;
import com.aliyun.oss.model.ObjectMetadata;
import com.example.adw.config.OssConfig;
import com.example.adw.dao.OssFile;
import com.example.adw.dto.ApiResponse;
import com.example.adw.mapper.OssFileMapper;
import com.example.adw.service.OssService;
import com.example.adw.util.FileUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.rmi.RemoteException;
import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class OssServiceImpl implements OssService {

    private final OSS ossClient;
    private final OssConfig ossConfig;

    @Autowired
    OssFileMapper ossFileMapper;

    @Override
    public OssFile uploadOssFile(MultipartFile file, Long userId) throws IOException {

        if (!FileUtils.isImageFile(file)){
            throw new RuntimeException("仅支持图片上传!!!");
        }

        long maxSize = 10*1024*1024;

        if (!FileUtils.isFileSizeValid(file, maxSize)){
            throw new RuntimeException("文件大小超过10MB");
        }

        //生成Oss存储的key
        String originalFileName = file.getOriginalFilename();

        String ossKey = FileUtils.generateOssKey(ossConfig.getDirPrefix(), originalFileName);

        //设置文件元信息
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentLength(file.getSize());
        objectMetadata.setContentType(FileUtils.getContentType(originalFileName));

        //上传到oss
        ossClient.putObject(ossConfig.getBucketName(),ossKey,file.getInputStream(),objectMetadata);

        //构建访问url
        String ossUrl = ossConfig.getDomain() + "/" + ossKey;

        //保存至数据库
        OssFile ossFile = new OssFile();
        ossFile.setFileName(originalFileName);
        ossFile.setOssUrl(ossUrl);
        ossFile.setOssKey(ossKey);
        ossFile.setFileSize(file.getSize());
        ossFile.setContentType(file.getContentType());
        ossFile.setUserId(userId);
        ossFile.setUploadTime(LocalDateTime.now());

        int i = ossFileMapper.insFile(ossFile);

        if (i != 1){
            throw new RemoteException("写入数据库错误!!!");
        }


        log.info("文件上传成功: {}, OSS Key: {}", originalFileName, ossKey);

        return ossFile;
    }

    @Override
    public ApiResponse<String> deleteOssFile(Integer id) {
        //根据id查询数据库中图片信息
        OssFile ossFile = ossFileMapper.selectOssById(id);

        return null;
    }
}
