package services;

import java.util.List;
import java.util.ArrayList;
import models.Book;

public class AuthorSearchStrategy implements SearchStrategy {
    @Override
    public List<Book> search(String query, List<Book> books){
        List<Book> results = new ArrayList<>();
        books.stream()
        .filter(b -> b.getAuthor().toLowerCase().contains(query.toLowerCase()))
        .forEach(results::add);
        return results;
    }
}