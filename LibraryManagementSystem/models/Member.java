package models;

import java.util.List;
import java.util.ArrayList;

public class Member {
    public String memberID;
    public String name;
    private List<Loan> loans = new ArrayList<>();

    public Member(String memberID, String name){
        this.memberID = memberID;
        this.name = name;
    }

    public List<Loan> getLoans(){
        return this.loans;
    }

    public boolean addLoan(Loan loan){
        this.loans.add(loan);
        return true;
    }

    public boolean removeLoan(Loan loan){
        this.loans.remove(loan);
        return true;
    }
}