package com.isazm.ecommerce.customer;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<String> createCustomer(@RequestBody @Valid CustomerRequest request){

        return new ResponseEntity<>(customerService.createCustomer(request), HttpStatus.CREATED);


    }
    @PutMapping
    public ResponseEntity<Void> updateCustomer(@RequestBody @Valid CustomerRequest request){
        customerService.updateCustomer(request);

        return ResponseEntity.accepted().build();
    }
    @GetMapping
    public ResponseEntity<List<CustomerResponse>> findAll() {

        return new ResponseEntity<>(customerService.findAllCustomers(), HttpStatus.OK);
    }
    @GetMapping("/exists/{customer-id}")
    public ResponseEntity<Boolean> existsById(@PathVariable("customer-id") String customerId){
        return new ResponseEntity<>(customerService.existsById(customerId),HttpStatus.OK);

    }
    @GetMapping("/{customer-id}")
    public ResponseEntity<CustomerResponse> findById(@PathVariable("customer-id") String customerId){
        return new ResponseEntity<>(customerService.findById(customerId),HttpStatus.OK);

    }
    @DeleteMapping("/customer-id")
    public ResponseEntity<Void> deleteCustomer(@PathVariable String customerId){

        customerService.deleteCustomer(customerId);

        return ResponseEntity.accepted().build();
    }
}
