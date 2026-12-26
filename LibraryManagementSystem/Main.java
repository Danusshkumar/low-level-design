import java.util.List;

import controllers.LibraryManagementSystem;
import models.*;
import services.AuthorSearchStrategy;

public class Main {
    public static void main(String[] args){
        LibraryManagementSystem lms = LibraryManagementSystem.getLMS();
        
        Member member1 = lms.getMember("1");
        lms.setSearchStategy(new AuthorSearchStrategy());
        List<Book> sResult1 = lms.search("Valluvar");
        Book thirukural = sResult1.stream().findFirst().get();
        Loan loan1 = lms.checkoutBook(member1, thirukural);
        lms.returnBook(member1, loan1);

        Member member2 = lms.getMember("2");
        lms.setSearchStategy(new AuthorSearchStrategy());
        List<Book> sResult2 = lms.search("Robert C. Martin");
        Book cleanCode = sResult2.stream().findFirst().get();
        Loan loan2 = lms.checkoutBook(member2, cleanCode);
        lms.returnBook(member2, loan2);

    }
}