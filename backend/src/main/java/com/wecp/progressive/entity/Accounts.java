package com.wecp.progressive.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
<<<<<<< HEAD
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
=======
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9

@Entity
public class Accounts implements Comparable<Accounts> {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
<<<<<<< HEAD
    private Integer accountId;
    // private int customerId;
    private double balance;
    @ManyToOne
    @JoinColumn(name="customerId")
    private Customers customer;
    
    public Accounts() {
    }
    
    public Accounts(int accountId, int customerId, double balance) {
        this.accountId = accountId;
        this.customer.setCustomerId(customerId);
        this.balance = balance;
    }
    
    // public Accounts(double balance, Customers customers) {
    //     this.balance = balance;
    //     this.customers = customers;
    // }
    
    public Integer getAccountId() {
=======
    private int accountId;
    private int customerId;
    private double balance;
    
    public Accounts() {
    }

    public Accounts(int accountId, int customerId, double balance) {
        this.accountId = accountId;
        this.customerId = customerId;
        this.balance = balance;
    }

    public int getAccountId() {
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

<<<<<<< HEAD
    // public int getCustomerId() {
    //     return customerId;
    // }

    public void setCustomerId(int customerId) {
        this.customer.setCustomerId(customerId);
=======
    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
<<<<<<< HEAD
    
    public Customers getCustomers() {
        return customer;
    }
    
    public void setCustomers(Customers customers) {
        this.customer = customers;
    }
=======
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9

    @Override
    public int compareTo(Accounts otherAccounts) {
        return Double.compare(this.getBalance(), otherAccounts.getBalance());
    }    
}