package com.wecp.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
// import java.util.Collections;
import java.util.Comparator;
import java.util.List;

<<<<<<< HEAD
import org.springframework.stereotype.Service;

import com.wecp.progressive.entity.Accounts;
import com.wecp.progressive.service.AccountService;

@Service
public class AccountServiceImplArraylist implements AccountService {
    private static List<Accounts> accountsList;

    public AccountServiceImplArraylist() {
        accountsList = new ArrayList<>();
    }
=======
import com.wecp.progressive.entity.Accounts;
import com.wecp.progressive.service.AccountService;

public class AccountServiceImplArraylist implements AccountService {
    private static List<Accounts> accountsList = new ArrayList<>();
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9

    @Override
    public List<Accounts> getAllAccounts() throws SQLException {
        return accountsList;
    }

    @Override
    public int addAccount(Accounts accounts) throws SQLException {
        accountsList.add(accounts);
        return accountsList.size();
    }

    @Override
    public List<Accounts> getAllAccountsSortedByBalance() throws SQLException {
        List<Accounts> sortedAccounts = accountsList;
        sortedAccounts.sort(Comparator.comparingDouble(Accounts::getBalance));
        return accountsList;
    }

    public void emptyArrayList() {
<<<<<<< HEAD
        accountsList.clear();
=======
        accountsList = new ArrayList<>();
>>>>>>> 836019a55c75d771679e98653d35c12dca69c6d9
    }
}