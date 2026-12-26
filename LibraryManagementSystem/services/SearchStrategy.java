package services;

import models.Book;
import java.util.List;

public interface SearchStrategy {
    public List<Book> search(String query, List<Book> books);
}