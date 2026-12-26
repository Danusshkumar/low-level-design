package FunctionalJava;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StreamUse {
    public static void main(String[] args){
        List<Person> ls = new ArrayList<>();
        ls.add(new Person("Danusshkumar", 22, false));
        ls.add(new Person("SomeName", 22, true));
        ls.add(new Person("SomeNam2", 42, true));
        ls.add(new Person("SomeName3", 16, false));

        Predicate<Person> major = p -> p.getAge() > 18;

        List<Person> majPersons = ls.stream()
        .filter(major)
        .collect(Collectors.toList());
        System.out.println(majPersons);
    }
}
