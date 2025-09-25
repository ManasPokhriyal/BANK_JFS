package com.wecp.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

<<<<<<< HEAD
import org.springframework.stereotype.Service;

import com.wecp.progressive.entity.Customers;
import com.wecp.progressive.service.CustomerService;

@Service
=======
import com.wecp.progressive.entity.Customers;
import com.wecp.progressive.service.CustomerService;

>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
public class CustomerServiceImplArraylist implements CustomerService {
    private static List<Customers> customersList = new ArrayList<>();

    @Override
    public List<Customers> getAllCustomers() throws SQLException {
        return customersList;
    }

    @Override
    public int addCustomer(Customers customers) throws SQLException {
        customersList.add(customers);
        return customersList.size();
    }

    @Override
    public List<Customers> getAllCustomersSortedByName() throws SQLException {
<<<<<<< HEAD
        List<Customers> sortedCustomers = getAllCustomers();
=======
        List<Customers> sortedCustomers = customersList;
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
        Collections.sort(sortedCustomers);
        return customersList;
    }

<<<<<<< HEAD
    @Override
=======
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
    public void emptyArrayList() {
        customersList = new ArrayList<>();
    }
}