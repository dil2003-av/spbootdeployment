package com.assignment.spbootdeployment.controller;

import com.assignment.spbootdeployment.dto.APIResponse;
import com.assignment.spbootdeployment.dto.CustomerDTO;
//import com.assignment.spbootdeployment.response.APIResponse;
import com.assignment.spbootdeployment.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
@Slf4j
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping
    public String getCustomer() {
        return "Hello World";
    }

    @PostMapping("/create")
    public ResponseEntity<APIResponse<List<String>>> createCustomer(@RequestBody CustomerDTO customerDTO) {

        log.trace("Customer creation trace");
        log.info("Customer creation request received");
        log.debug("Customer details: {}", customerDTO);
        log.warn("Customer creation warning (if any)");
        log.error("Customer creation error log (for testing)");

        customerService.saveCustomer(customerDTO);

        return new ResponseEntity<>(
                new APIResponse<>(201, "Customer created successfully", null),
                HttpStatus.CREATED
        );
    }
}
