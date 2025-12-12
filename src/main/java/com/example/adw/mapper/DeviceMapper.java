package com.example.adw.mapper;

import com.example.adw.dao.Device;
import com.example.adw.dto.DeviceQueryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface DeviceMapper {


    List<Device> selectDeviceList(DeviceQueryDTO deviceQueryDTO);
}
