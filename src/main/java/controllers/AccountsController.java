package controllers;

import mock.ImplAccountDAO;
import models.Account;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;

import java.util.List;

public class AccountsController {

    static AccountService accountService = new AccountService(new ImplAccountDAO());

    public static void config(JavalinConfig config) {
        String resource = "/accounts";
        config.routes.get(resource, AccountsController::getAccounts);
        config.routes.get(resource + "/filter", AccountsController::getAccountsFilter);
    }

    private static void getAccounts(Context context) {
        // TODO: Verificar req
        List<Account> accounts = accountService.getAccounts();
        StringBuilder resut = new StringBuilder();
        for (Account account : accounts) {
            resut.append(account);
        }
        context.result(resut.toString());
    }

    private static void getAccountsFilter(Context context) {
        List<Account> accounts = accountService.getAccountsFilter();
        StringBuilder resut = new StringBuilder();
        for (Account account : accounts) {
            resut.append(account);
        }
        context.result(resut.toString());
    }
}