package models;

import java.util.UUID;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

public class Book {

    private String bookId;
    private String title;
    private String author;
    private List<BookCopy> bookCopies = new ArrayList<>();

    public Book(String title, String author){
        this.bookId = UUID.randomUUID().toString();
        this.title = title;
        this.author = author;
        for(int i = 0;i<5;i++)
            bookCopies.add(new BookCopy(this));
    }

    public boolean isAvailable(){
        return bookCopies.stream().anyMatch(b -> b.isAvailable());
    }

    public Optional<BookCopy> getBookCopy(){
        return bookCopies.stream().filter(b -> b.isAvailable()).findFirst();
    }

    public String getTitle(){
        return this.title;
    }

    public String getAuthor(){
        return this.author;
    }
}