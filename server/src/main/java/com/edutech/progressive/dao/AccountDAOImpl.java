package com.edutech.progressive.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.entity.Accounts;

public class AccountDAOImpl implements AccountDAO{
    private List<Accounts> accountsList=new ArrayList<>();

    @Override
    public int addAccount(Accounts accounts) throws SQLException{
     return -1;
    }

    @Override
    public Accounts getAccountById(int accountId) throws SQLException{
        return null;
    }

    @Override
    public void updateAccount(Accounts accounts)throws SQLException{
  
    }

    @Override
    public void deleteAccount(int accountId) {

    }

    @Override
    public List<Accounts> getAllAccounts() throws SQLException{
            return null;
    }

    
    public List<Accounts> getAllAccountsByCustomer(int customer_id)throws SQLException{
        List<Accounts> li=new ArrayList<>();
        return li;
    }

}
