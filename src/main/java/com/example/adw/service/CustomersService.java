package com.example.adw.service;

import com.example.adw.dao.Customers;
import com.example.adw.dto.ApiResponse;
import com.example.adw.dto.CustomersDTO;

import java.util.List;

public interface CustomersService {

    ApiResponse<String> createCustomers(CustomersDTO customersDTO);

    Customers getCustomersById(Integer id);

    List<Customers> getCustomersList(CustomersDTO customersDTO);

    ApiResponse<String> updateCustomersById(Integer id, CustomersDTO customersDTO);

    ApiResponse<String> deleteCustomersById(Integer id);
}
