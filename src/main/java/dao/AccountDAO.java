package dao;

import models.Account;

import java.util.List;

public interface AccountDAO {
    List<Account> getAccounts();
    List<Account> getAccountsFilter();
}
