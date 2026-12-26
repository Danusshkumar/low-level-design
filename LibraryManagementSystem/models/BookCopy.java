package models;

import java.util.UUID;

public class BookCopy {
    private String bookCopyID;
    public boolean isAvailable;
    public Book book;

    public BookCopy(Book book){
        this.bookCopyID = UUID.randomUUID().toString();
        this.isAvailable = true;
        this.book = book;
    }
    
    public boolean isAvailable(){
        return this.isAvailable;
    }

    public void checkoutBook(){
        System.out.println("Book Copy " + this.bookCopyID + " Checked out");
        this.isAvailable = false;
    }
    
    public void returnBook(){
        System.out.println("Book Copy " + this.bookCopyID + " Returned");
        this.isAvailable = true;
    }
}