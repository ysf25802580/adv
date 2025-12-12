package com.example.adw.dto;

import java.util.List;
import java.util.Collections;

public class ApiResponse<T> {
    private int code;
    private String message;
    private T data;

    public ApiResponse() {}

    public ApiResponse(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // 成功响应
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(200, "成功", data);
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(200, message, data);
    }

    // 专门针对List的成功响应
    public static <T> ApiResponse<List<T>> successList(List<T> data) {
        return new ApiResponse<>(200, "成功", data);
    }

    public static <T> ApiResponse<List<T>> successList(String message, List<T> data) {
        return new ApiResponse<>(200, message, data);
    }

    // 空列表的成功响应
    public static <T> ApiResponse<List<T>> successEmptyList() {
        return new ApiResponse<>(200, "成功", Collections.emptyList());
    }

    public static <T> ApiResponse<List<T>> successEmptyList(String message) {
        return new ApiResponse<>(200, message, Collections.emptyList());
    }

    // 分页列表的成功响应
    public static <T> ApiResponse<PageResult<T>> successPage(List<T> data, long total, int page, int size) {
        PageResult<T> pageResult = new PageResult<>(data, total, page, size);
        return new ApiResponse<>(200, "成功", pageResult);
    }

    public static <T> ApiResponse<PageResult<T>> successPage(String message, List<T> data, long total, int page, int size) {
        PageResult<T> pageResult = new PageResult<>(data, total, page, size);
        return new ApiResponse<>(200, message, pageResult);
    }

    // 失败响应
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(500, message, null);
    }

    public static <T> ApiResponse<T> error(int code, String message) {
        return new ApiResponse<>(code, message, null);
    }

    // 参数错误
    public static <T> ApiResponse<T> badRequest(String message) {
        return new ApiResponse<>(400, message, null);
    }

    // 未授权
    public static <T> ApiResponse<T> unauthorized(String message) {
        return new ApiResponse<>(401, message, null);
    }

    // 未找到
    public static <T> ApiResponse<T> notFound(String message) {
        return new ApiResponse<>(404, message, null);
    }

    // Getter和Setter
    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    // 分页结果内部类
    public static class PageResult<T> {
        private List<T> list;
        private long total;
        private int page;
        private int size;
        private int totalPages;

        public PageResult() {}

        public PageResult(List<T> list, long total, int page, int size) {
            this.list = list;
            this.total = total;
            this.page = page;
            this.size = size;
            this.totalPages = (int) Math.ceil((double) total / size);
        }

        // Getter和Setter
        public List<T> getList() {
            return list;
        }

        public void setList(List<T> list) {
            this.list = list;
        }

        public long getTotal() {
            return total;
        }

        public void setTotal(long total) {
            this.total = total;
        }

        public int getPage() {
            return page;
        }

        public void setPage(int page) {
            this.page = page;
        }

        public int getSize() {
            return size;
        }

        public void setSize(int size) {
            this.size = size;
        }

        public int getTotalPages() {
            return totalPages;
        }

        public void setTotalPages(int totalPages) {
            this.totalPages = totalPages;
        }
    }
}