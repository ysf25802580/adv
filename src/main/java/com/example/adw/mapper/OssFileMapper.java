package com.example.adw.mapper;

import com.example.adw.dao.OssFile;
import com.example.adw.dao.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OssFileMapper {
    int insFile(OssFile ossFile);

    OssFile selectOssById(Integer id);
}
