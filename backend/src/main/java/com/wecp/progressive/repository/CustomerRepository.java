package com.wecp.progressive.repository;

<<<<<<< HEAD
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wecp.progressive.entity.Customers;

@Repository
public interface CustomerRepository extends JpaRepository<Customers, Integer> {
    Customers findByCustomerId(int customerId);
    void deleteByCustomerId(int customerId);
=======

public interface CustomerRepository  {

>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
}
