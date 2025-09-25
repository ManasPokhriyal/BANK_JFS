package com.wecp.progressive.entity;
import java.util.Date;
// import java.sql.Date;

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
public class Transactions {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
<<<<<<< HEAD
    private Integer transactionId;
    // private int accountId;
    private double amount;
    private String transactionType;
    private Date transactionDate;
    @ManyToOne
    @JoinColumn(name = "accountId")
    private Accounts account;
=======
    private int transactionId;
    private int accountId;
    private double amount;
    private String transactionType;
    private Date transactionDate;
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
    
    public Transactions() {
    }

    public Transactions(int transactionId, int accountId, double amount, Date transactionDate, String transactionType) {
        this.transactionId = transactionId;
<<<<<<< HEAD
        this.account.setAccountId(accountId);
=======
        this.accountId = accountId;
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
        this.amount = amount;
        this.transactionType = transactionType;
        this.transactionDate = transactionDate;
    }

<<<<<<< HEAD
    public Transactions(double amount, String transactionType, Date transactionDate, Accounts accounts) {
        this.amount = amount;
        this.transactionType = transactionType;
        this.transactionDate = transactionDate;
        this.account = accounts;
    }

    public Integer getTransactionId() {
=======
    public int getTransactionId() {
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

<<<<<<< HEAD
    // public int getAccountId() {
    //     return accountId;
    // }

    public void setAccountId(int accountId) {
        this.account.setAccountId(accountId);
=======
    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    } 
<<<<<<< HEAD

    public Accounts getAccount() {
        return account;
    }

    public void setAccount(Accounts accounts) {
        this.account = accounts;
    }
=======
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
}