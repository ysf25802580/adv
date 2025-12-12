package com.example.adw.service.impl;

import com.example.adw.dao.Device;
import com.example.adw.dto.DeviceQueryDTO;
import com.example.adw.dto.UploadResult;
import com.example.adw.repository.DeviceRepository;
import com.example.adw.mapper.DeviceMapper;
import com.example.adw.service.DeviceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class DeviceServiceImpl implements DeviceService {
    @Autowired
    DeviceMapper deviceMapper;

    @Autowired
    ExcelService excelService;

    @Autowired
    DeviceRepository deviceRepository;

    @Override
    public List <Device> selectDeviceList(DeviceQueryDTO deviceQueryDTO) {

        List<Device> deviceList = deviceMapper.selectDeviceList(deviceQueryDTO);
        return deviceList;
    }

    @Override
    public UploadResult uploadDeviceFormExcel(MultipartFile file) {
        UploadResult result = new UploadResult();
        ArrayList<String> errorMessages = new ArrayList<>();

        try {
            List<Device> devices = excelService.processExcelFile(file);
            result.setFailCount(devices.size());

            for (Device device : devices) {
                try {
                    //检测设备编号是否存在
                    if (deviceRepository.existsByDeviceNumber(device.getDeviceNumber())){
                        log.error("设备编号已存在:"+device.getDeviceNumber());
                        errorMessages.add("设备编号已存在:"+device.getDeviceNumber());
                        result.setFailCount(result.getFailCount()+1);
                        continue;
                    }

                    //保存设备信息
                    deviceRepository.save(device);
                    result.setSuccessCount(result.getSuccessCount()+1);

                }catch (Exception e){
                    errorMessages.add("设备保存失败:"+device.getDeviceNumber());

                    result.setFailCount(result.getFailCount()+1);
                }
            }

        } catch (IOException e) {
            errorMessages.add("文件读取失败:"+e.getMessage());
            result.setFailCount(result.getTotalCount());
        }catch (Exception e){
            errorMessages.add("系统错误: " + e.getMessage());
            result.setFailCount(result.getTotalCount());
        }


        result.setErrorMessages(errorMessages);

        return result;
    }
}
