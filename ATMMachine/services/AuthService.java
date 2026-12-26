package services;
import java.util.List;
import java.util.ArrayList;

import models.Account;

public class AuthService {
    private List<Account> accounts = new ArrayList<>();
    private static AuthService authService = new AuthService();

    private AuthService(){

    }

    {
        accounts.add(new Account(1, "A", 11, 5000));
        accounts.add(new Account(2, "B", 22, 1000));
        accounts.add(new Account(3, "C", 33, 1000));
        accounts.add(new Account(4, "D", 44, 1000));
        accounts.add(new Account(5, "E", 55, 1000));

    }

    public static AuthService getAuthService(){
        return authService;
    }

    public boolean isAuthenticated(int accountNo, int pin){
        for(Account account: accounts){
            if(account.authenticate(accountNo, pin)){
                return true;
            }
        }
        return false;
    }

    public Account getAccount(int accountNo, int pin){
        for(Account account: accounts){
            if(account.authenticate(accountNo, pin)){
                return account;
            }
        }
        return null;
    }
}