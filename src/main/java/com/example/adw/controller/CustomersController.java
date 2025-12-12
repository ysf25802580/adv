package com.example.adw.controller;

import com.example.adw.dao.Customers;
import com.example.adw.dto.ApiResponse;
import com.example.adw.dto.CustomersDTO;
import com.example.adw.service.CustomersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin("")
public class CustomersController {


    @Autowired
    CustomersService customersService;

    //新建客户
    @RequestMapping("/create")
    public ApiResponse<String> createCustomers(CustomersDTO customersDTO) {

        if (customersDTO.getCustomerName() == null || "".equals(customersDTO.getCustomerName())) {
            return ApiResponse.error("客户名为空，请重新输入");
        }

        ApiResponse<String> customers = customersService.createCustomers(customersDTO);

        if (customers.getCode() != 200) {
            return ApiResponse.error(customers.getMessage());
        }
        return ApiResponse.success(customers.getMessage());
    }

    //根据id查询客户信息
    @RequestMapping("/getCustomersById")
    public ApiResponse<Customers> getCustomersById(@RequestParam("id") Integer id) {

        if (id == null) {
            return ApiResponse.error("id为空，请输入客户id");
        }

        Customers customers = customersService.getCustomersById(id);

        return ApiResponse.success(customers);
    }


    //查询客户列表
    @RequestMapping("/customerList")
    public ApiResponse<List<Customers>>  getCustomersList(CustomersDTO customersDTO) {
        if (customersDTO == null) {
            return ApiResponse.error("参数为空!!!!");
        }

        List<Customers> customers = customersService.getCustomersList(customersDTO);

        return ApiResponse.success(customers);
    }

    //根据id修改客户信息
    @RequestMapping("updateCustomer")
    public ApiResponse<String>  updateCustomer(CustomersDTO customersDTO) {
        if (customersDTO.getId() == null) {
            return ApiResponse.error("传入的数据错误!!!");
        }

        ApiResponse<String> result = customersService.updateCustomersById(customersDTO.getId(),customersDTO);

        return result;
    }

    //根据id删除客户
    @RequestMapping("delCustomer")
    public ApiResponse<String> deleteCustomersById(@RequestParam("id") Integer id) {
        if (id == null) {
            return ApiResponse.error("id为空，修改失败!!!");
        }

        ApiResponse<String> stringApiResponse = customersService.deleteCustomersById(id);
        return stringApiResponse;
    }



}



