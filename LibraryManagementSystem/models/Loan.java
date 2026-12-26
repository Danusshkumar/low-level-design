package models;

import java.util.Date;
import java.util.UUID;

public class Loan {
    public String loanID;
    public Date checkoutDate;
    private Member member;
    private BookCopy bookCopy;

    public Loan(Member member, BookCopy bookCopy){
        this.loanID = UUID.randomUUID().toString();
        this.member = member;
        this.bookCopy = bookCopy;
        this.checkoutDate = new Date();
    }

    public Member getMember(){
        return this.member;
    }

    public BookCopy getBookCopy(){
        return this.bookCopy;
    }


}