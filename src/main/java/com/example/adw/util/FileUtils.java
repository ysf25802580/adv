package com.example.adw.util;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.Date;

@Slf4j
public class FileUtils {
    /**
     * 生成OSS存储的key（包含目录和文件名）
     */
    public static String generateOssKey(String dirPrefix, String originalFilename) {
        String fileExtension = FileUtil.extName(originalFilename);
        String fileName = IdUtil.fastSimpleUUID() + "." + fileExtension;

        // 按日期分目录：upload/images/2023/12/01/filename.jpg
        String datePath = DateUtil.format(new Date(), "yyyy/MM/dd");
        return dirPrefix + datePath + "/" + fileName;
    }

    /**
     * 获取文件类型
     */
    public static String getContentType(String filename) {
        String extension = FileUtil.extName(filename).toLowerCase();
        switch (extension) {
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "gif":
                return "image/gif";
            case "bmp":
                return "image/bmp";
            case "webp":
                return "image/webp";
            default:
                return "application/octet-stream";
        }
    }

    /**
     * 验证图片文件类型
     */
    public static boolean isImageFile(MultipartFile file) {
        String contentType = file.getContentType();
        return contentType != null && contentType.startsWith("image/");
    }

    /**
     * 验证文件大小
     */
    public static boolean isFileSizeValid(MultipartFile file, long maxSize) {
        return file.getSize() <= maxSize;
    }

}
