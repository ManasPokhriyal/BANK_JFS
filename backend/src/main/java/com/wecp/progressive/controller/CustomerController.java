package com.wecp.progressive.controller;


import com.wecp.progressive.entity.Customers;
import com.wecp.progressive.entity.Transactions;
<<<<<<< HEAD
// import com.wecp.progressive.service.CustomerService;
import com.wecp.progressive.service.impl.CustomerServiceImplArraylist;
import com.wecp.progressive.service.impl.CustomerServiceImplJpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
// import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerServiceImplArraylist customerServiceArraylist;

    @Autowired
    private CustomerServiceImplJpa customerServiceImplJpa;

    @GetMapping
    public ResponseEntity<List<Customers>> getAllCustomers() throws SQLException {
        return new ResponseEntity<>(customerServiceImplJpa.getAllCustomers(), HttpStatus.OK);
    }

    @GetMapping("/{customerId}")
    public Customers getCustomerById(@PathVariable int customerId) throws SQLException {
        return customerServiceImplJpa.getCustomerById(customerId);
    }

    @GetMapping("/fromArrayList")
    public List<Customers> getAllCustomersFromArrayList() throws SQLException {
        return customerServiceArraylist.getAllCustomers();
    }

    @GetMapping("/fromArrayList/all")
    public List<Customers> getAllCustomersSortedByNameFromArrayList() throws SQLException {
        return customerServiceArraylist.getAllCustomersSortedByName();
    }

    @PostMapping
    public ResponseEntity<Integer> addCustomer(@RequestBody Customers customers) throws SQLException {
        return new ResponseEntity<>(customerServiceImplJpa.addCustomer(customers), HttpStatus.CREATED);
    }

    @PostMapping("/toArrayList")
    public ResponseEntity<Integer> addCustomerToArrayList(Customers customers) throws SQLException {
        return new ResponseEntity<>(customerServiceArraylist.addCustomer(customers), HttpStatus.CREATED);
    }

    @PutMapping("/{customerId}")
    public void updateCustomer(@PathVariable int customerId, @RequestBody Customers customers) throws SQLException {
        customers.setCustomerId(customerId);
        customerServiceImplJpa.updateCustomer(customers);
    }

    @DeleteMapping("/{customerId}")
    public void deleteCustomer(int customerId) throws SQLException {
        customerServiceImplJpa.deleteCustomer(customerId);
=======
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerController {

    public ResponseEntity<List<Customers>> getAllCustomers() {
        return null;
    }

    public ResponseEntity<Customers> getCustomerById(int customerId) {
        return null;
    }

    public ResponseEntity<Integer> addCustomer(Customers customers) {
        return null;
    }

    public ResponseEntity<Void> updateCustomer(int customerId, Customers customers) {
        return null;
    }
    public ResponseEntity<Void> deleteCustomer(int customerId) {
        return null;
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
    }

    public ResponseEntity<List<Transactions>> getAllTransactionsByCustomerId(int customerId) {
        return null;
    }
}
