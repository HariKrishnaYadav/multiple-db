package com.hky.recommendation.controller;

import com.hky.recommendation.entity.Customer;
import com.hky.recommendation.service.CustomerService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private  final CustomerService service;

    @Autowired
    public CustomerController(CustomerService service) {
        this.service = service;
    }



    @GetMapping(value="/all", headers="X-API-VERSION=1")
    public List<Customer> getAllCustomerV1() {
        return service.getAllCustomers();
    }

    @GetMapping(value="/all", headers="X-API-VERSION=2")
    public List<Customer> getAllCustomerV2() {
        return service.getAllCustomers();
    }

    @GetMapping(value="/customers", produces="application/vnd.company.app-v3+json")
    public List<Customer> getAllCustomerV3() {
        return service.getAllCustomers();
    }
}
