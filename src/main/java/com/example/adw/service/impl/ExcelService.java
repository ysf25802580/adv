package com.example.adw.service.impl;

import com.example.adw.dao.Device;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

@Slf4j
@Service
public class ExcelService {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 处理excel信息
     */
    public List<Device> processExcelFile(MultipartFile file) throws IOException {
        List<Device> devices = new ArrayList<>();

        try(Workbook workbook = new XSSFWorkbook(file.getInputStream())){
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> iterator = sheet.iterator();

            // 跳过第一行（表头）
            if (iterator.hasNext()){
                iterator.next();
            }

            while (iterator.hasNext()){
                Row row = iterator.next();
                Device device = convertRowToDevice(row);
                if (device != null){
                    devices.add(device);
                }
            }
        }

        return devices;
    }

    /**
     * 将行数据转换为Device对象
     */
    private Device convertRowToDevice(Row row){
        if (row == null) {
            return null;
        }

        try {
            Device device = new Device();

            // 使用安全的方式获取所有列，包括空列
            String id = getSafeCellStringValue(row,0);
            device.setId(convertToInteger(id,0));
            device.setDeviceNumber(getSafeCellStringValue(row, 1)); // id列
            device.setDeviceName(getSafeCellStringValue(row, 2));   // device_number列
            device.setDeviceType(getSafeCellStringValue(row, 3));   // device_type列
            device.setDeviceModel(getSafeCellStringValue(row, 4));  // device_model列（空列）
            device.setSoftwareVersion(getSafeCellStringValue(row, 5)); // software_version列

            // 处理onlineStatus（第5列）
            String statusStr = getSafeCellStringValue(row, 6);
            device.setOnlineStatus(convertToInteger(statusStr, 0));

            device.setCustomerName(getSafeCellStringValue(row, 7));
            device.setQrCode(getSafeCellStringValue(row, 8));


            device.setCreateTime(new Date());

            device.setUpdateTime(new Date());

            // 处理isDeleted（第8列）
            String deletedStr = getSafeCellStringValue(row, 11);
            device.setIsDeleted(convertToInteger(deletedStr, 0));



            // 调试信息：打印当前行的所有单元格值
            log.info("第{}行数据: deviceNumber={}, deviceName={}, deviceType={}, deviceModel={}, softwareVersion={}, onlineStatus={}, customerName={}, qrCode={}, isDeleted={}",
                    row.getRowNum() + 1,
                    device.getDeviceNumber(),
                    device.getDeviceName(),
                    device.getDeviceType(),
                    device.getDeviceModel(),
                    device.getSoftwareVersion(),
                    device.getOnlineStatus(),
                    device.getCustomerName(),
                    device.getQrCode(),
                    device.getIsDeleted());

            return device;

        } catch (Exception e) {
            log.error("转换Excel行数据失败,行号:{}", row.getRowNum() + 1, e);
            return null;
        }
    }

    /**
     * 安全获取单元格的字符串值
     * 使用 CREATE_NULL_AS_BLANK 确保所有列都能返回单元格对象
     */
    private String getSafeCellStringValue(Row row, int columnIndex) {
        if (row == null) {
            return "";
        }

        // 使用 CREATE_NULL_AS_BLANK 策略，确保即使单元格不存在也会创建空白单元格
        Cell cell = row.getCell(columnIndex, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);

        return getCellStringValue(cell);
    }

    /**
     * 获取单元格的值
     */
    private String getCellStringValue(Cell cell) {
        if (cell == null || cell.getCellType() == CellType.BLANK) {
            return "";
        }

        try {
            switch (cell.getCellType()) {
                case STRING:
                    return cell.getStringCellValue().trim();
                case NUMERIC:
                    if (DateUtil.isCellDateFormatted(cell)) {
                        return cell.getLocalDateTimeCellValue().format(formatter);
                    } else {
                        // 处理数字格式
                        double numericValue = cell.getNumericCellValue();
                        if (numericValue == Math.floor(numericValue) && !Double.isInfinite(numericValue)) {
                            // 整数
                            return String.valueOf((long) numericValue);
                        } else {
                            // 小数
                            return String.valueOf(numericValue);
                        }
                    }
                case BOOLEAN:
                    return String.valueOf(cell.getBooleanCellValue());
                case FORMULA:
                    // 对于公式单元格，尝试获取计算结果
                    try {
                        switch (cell.getCachedFormulaResultType()) {
                            case STRING:
                                return cell.getStringCellValue().trim();
                            case NUMERIC:
                                double formulaValue = cell.getNumericCellValue();
                                if (formulaValue == Math.floor(formulaValue) && !Double.isInfinite(formulaValue)) {
                                    return String.valueOf((long) formulaValue);
                                } else {
                                    return String.valueOf(formulaValue);
                                }
                            case BOOLEAN:
                                return String.valueOf(cell.getBooleanCellValue());
                            default:
                                return "";
                        }
                    } catch (Exception e) {
                        return "";
                    }
                default:
                    return "";
            }
        } catch (Exception e) {
            log.warn("获取单元格值失败，返回空字符串", e);
            return "";
        }
    }

    /**
     * 安全转换为整数
     */
    private Integer convertToInteger(String value, Integer defaultValue) {
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            // 处理可能的小数点（如 "1.0"）
            if (value.contains(".")) {
                return (int) Double.parseDouble(value);
            }
            return Integer.valueOf(value.trim());
        } catch (NumberFormatException e) {
            log.warn("数值转换失败: {}, 使用默认值: {}", value, defaultValue);
            return defaultValue;
        }
    }
}