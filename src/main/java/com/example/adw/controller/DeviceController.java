package com.example.adw.controller;

import com.example.adw.dao.Device;
import com.example.adw.dto.ApiResponse;
import com.example.adw.dto.DeviceDTO;
import com.example.adw.dto.DeviceQueryDTO;
import com.example.adw.dto.UploadResult;
import com.example.adw.service.DeviceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


@Slf4j
@RestController
@RequestMapping("/api/device")
@CrossOrigin("")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    //列表查询
    @GetMapping("/list")
    @ResponseBody
    public ApiResponse<List<Device>> getDeviceList(DeviceQueryDTO deviceQueryDTO){
        List<Device> result = deviceService.selectDeviceList(deviceQueryDTO);

        return ApiResponse.successList(result);
    }


    //根据excel表上传写入数据库信息
    @PostMapping("/upload")
    public ApiResponse<UploadResult> uploadDevice(@RequestParam("file") MultipartFile file){

        try {

            //检测文件是否为空
            if (file.isEmpty()) {
                return ApiResponse.error("请选择要上传的文件");
            }

            String filename = file.getOriginalFilename();

            if (filename == null || (!filename.endsWith(".xlsx") && !filename.endsWith(".xls"))) {
                return ApiResponse.error("只支持xls或者xlsx文件");
            }

            UploadResult result = deviceService.uploadDeviceFormExcel(file);

            if (result.getFailCount() > 0) {
                return ApiResponse.success("上传文件成功！！", result);
            } else {
                return ApiResponse.success("导入设备信息成功!!!", result);
            }
        }catch (Exception e){
            log.error("设备信息导入失败!!!"+e.getMessage());
            return ApiResponse.error("设备信息导入失败:"+e.getMessage());
        }



    }
}
