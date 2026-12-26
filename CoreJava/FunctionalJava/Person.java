package FunctionalJava;

public class Person {
    private String name;
    private int age;
    private boolean isMarried;
    
    public Person(String name, int age, boolean isMarried){
        this.name = name;
        this.age = age;
        this.isMarried = isMarried;
    }

    public int getAge(){
        return age;
    }

    @Override
    public String toString(){
        return "Person("+ name + ", " + age + ", " + isMarried + ")";
    }
}