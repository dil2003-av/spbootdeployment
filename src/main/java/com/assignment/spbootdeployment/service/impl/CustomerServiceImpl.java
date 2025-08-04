package com.assignment.spbootdeployment.service.impl;

import com.assignment.spbootdeployment.dto.CustomerDTO;
import com.assignment.spbootdeployment.entity.Customer;
import com.assignment.spbootdeployment.repository.CustomerRepository;
import com.assignment.spbootdeployment.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;

    @Override
    public void saveCustomer(CustomerDTO customerDTO) {
        if (customerDTO == null) {
            throw new IllegalArgumentException("CustomerDTO cannot be null");
        }
        Customer customer = modelMapper.map(customerDTO, Customer.class);
        customerRepository.save(customer);
    }
}
