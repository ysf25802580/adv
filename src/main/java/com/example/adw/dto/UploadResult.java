package com.example.adw.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class UploadResult {

    private int totalCount;
    private int successCount;
    private int failCount;
    private List<String> errorMessages;

    public UploadResult(){
        this.totalCount = 0;
        this.successCount = 0;
        this.failCount = 0;
    }
}
