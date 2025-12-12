package com.example.adw.service.impl;

import com.example.adw.dao.Customers;
import com.example.adw.dto.ApiResponse;
import com.example.adw.dto.CustomersDTO;
import com.example.adw.mapper.CustomersMapper;
import com.example.adw.service.CustomersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class CustomersServiceImpl implements CustomersService {

    @Autowired
    CustomersMapper customersMapper;

    @Override
    public ApiResponse<String> createCustomers(CustomersDTO customersDTO) {

        int customers = customersMapper.createCustomers(customersDTO);

        if (customers == 1){
            return ApiResponse.success("success");
        }


        return ApiResponse.error("fail");
    }

    @Override
    public Customers getCustomersById(Integer id) {

        Customers customers = customersMapper.getCustomersById(id);

        return ApiResponse.success(customers).getData();
    }

    @Override
    public List<Customers> getCustomersList(CustomersDTO customersDTO) {

        List<Customers> customersList = customersMapper.getCustomersList(customersDTO);

        return customersList;
    }

    @Override
    public ApiResponse<String> updateCustomersById(Integer id, CustomersDTO customersDTO) {

        Customers customersById = customersMapper.getCustomersById(id);
        if (customersById == null){
            return ApiResponse.error("fail");
        }
        int i = customersMapper.updateCustomersById(customersById.getId(), customersDTO);

        if (i == 1){
            return ApiResponse.success("success");
        }

        return ApiResponse.error("fail");
    }

    @Override
    public ApiResponse<String> deleteCustomersById(Integer id) {

        Customers customersById = customersMapper.getCustomersById(id);
        if (customersById == null){
            return ApiResponse.error("数据库中不存在!!!");
        }

        CustomersDTO customersDTO = new CustomersDTO();
        customersDTO.setStatus("0");

        int i = customersMapper.updateCustomersById(id, customersDTO);
        if (i == 1){
            return ApiResponse.success("success");
        }
        return ApiResponse.error("fail");
    }


}
