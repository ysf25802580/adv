package com.example.adw.service;

import com.example.adw.dao.Device;
import com.example.adw.dto.DeviceQueryDTO;
import com.example.adw.dto.UploadResult;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface DeviceService {
    List<Device> selectDeviceList(DeviceQueryDTO deviceQueryDTO);

    UploadResult uploadDeviceFormExcel(MultipartFile file);
}
