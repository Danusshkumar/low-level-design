package controllers;

import java.util.List;
import java.util.ArrayList;

import models.*;
import services.AuthorSearchStrategy;
import services.SearchStrategy;

public class LibraryManagementSystem {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private SearchStrategy searchStrategy = new AuthorSearchStrategy();
    private static LibraryManagementSystem lms = new LibraryManagementSystem();

    private LibraryManagementSystem(){
        books.add(new Book("Clean Code", "Robert C. Martin"));
        books.add(new Book("ABCD", "Alphabet"));
        books.add(new Book("Agni Siragugal", "Abdul Kalam"));
        books.add(new Book("Thirukkural", "Valluvar"));
        books.add(new Book("My Story", "Danusshkumar"));

        members.add(new Member("1", "Member1"));
        members.add(new Member("2", "Danusshkumar"));
        members.add(new Member("3", "Member3"));
        members.add(new Member("4", "Member4"));
        members.add(new Member("5", "Member5"));
    }

    public static LibraryManagementSystem getLMS(){
        return lms;
    }

    public Member getMember(String memberId){
        return members.stream()
        .filter(m -> m.memberID.equals(memberId))
        .findFirst().get();
    }

    public Loan checkoutBook(Member member, Book book){
        BookCopy bookCopy = book.getBookCopy().get();
        bookCopy.checkoutBook();
        Loan loan = new Loan(member, bookCopy);
        member.addLoan(loan);
        return loan;
    }

    public void returnBook(Member member, Loan loan){
        BookCopy copy = loan.getBookCopy();
        copy.returnBook();
        member.removeLoan(loan);
    }

    public void setSearchStategy(SearchStrategy searchStrategy){
        this.searchStrategy = searchStrategy;
    }

    public List<Book> search(String query){
        return this.searchStrategy.search(query, books);
    }

}