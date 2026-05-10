package project004;

public abstract class Person {

    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name;}

    public int getAge() { return age; }

    // ABSTRACT METHOD (Polymorphism use)
    public abstract String getRole();

    public abstract double calculatePerformance();

    public abstract String getGrade();
}