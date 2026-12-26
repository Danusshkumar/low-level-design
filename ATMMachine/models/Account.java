package models;
import java.util.ArrayList;
import java.util.List;

import enums.TransactionType;

public class Account {
    private int accountNo;
    private String accountHolderName;
    private int pin;
    private int availableBalance;
    private List<Transaction> transactions = new ArrayList<>();

    public Account(int accountNo, String accountHolderName, int pin, int availableBalance){
        this.accountNo = accountNo;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.availableBalance = availableBalance;
    }

    public int getAvailableBalance(){
        return this.availableBalance;
    }

    public boolean authenticate(int accountNo, int pin){
        return this.accountNo == accountNo && this.pin == pin;
    }

    public void addTransaction(Transaction transaction){
        transactions.add(transaction);
    }

    public int transactionsSize(){
        return transactions.size();
    }

    public boolean withdraw(int amount){
        if(this.availableBalance < amount){
            this.addTransaction(new Transaction(
                this.transactionsSize(),
                TransactionType.WITHDRAW,
                amount,
                false
            ));
            System.out.println("Insufficient Balance");
            return false;
        }
        System.out.println("Rs. " + amount + " withdrawn");
        this.availableBalance -= amount;
        this.addTransaction(new Transaction(
            this.transactionsSize(),
            TransactionType.WITHDRAW,
            amount,
            true
        ));
        return true;
    }

    public boolean deposit(int amount){
        System.out.println("Rs. " + amount + " deposited");
        this.availableBalance += amount;
        this.addTransaction(new Transaction(
            this.transactionsSize(),
            TransactionType.DEPOSIT,
            amount,
            true
        ));
        return true;
    }

    public boolean inquiry(){
        System.out.println("The Account balance is " + this.availableBalance);
        this.addTransaction(new Transaction(
            this.transactionsSize(),
            TransactionType.INQUIRY,
            this.getAvailableBalance(),
            true
        ));
        return true;
    }
}