package fpoly;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;

        if (age < 0) {
            throw new IllegalArgumentException("Invalid age");
        }

        this.age = age;
    }
}
