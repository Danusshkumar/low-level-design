package models;
import enums.TransactionType;

public class Transaction {
    private int transactionId;
    private TransactionType transactionType;
    private int amount;
    private boolean status;
    
    public Transaction(int transactionId, TransactionType transactionType, int amount, boolean status){
        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.status = status;
    }
}