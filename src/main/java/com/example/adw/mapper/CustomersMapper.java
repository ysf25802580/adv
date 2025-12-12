package com.example.adw.mapper;

import com.example.adw.dao.Customers;
import com.example.adw.dto.ApiResponse;
import com.example.adw.dto.CustomersDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CustomersMapper {

    int createCustomers(CustomersDTO customersDTO);

    Customers getCustomersById(Integer id);

    List<Customers> getCustomersList(CustomersDTO customersDTO);

    int updateCustomersById(int id,CustomersDTO customersDTO);
}
