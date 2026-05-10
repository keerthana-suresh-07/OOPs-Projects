package project002;

public class Employee {

    private String firstName;
    private String lastName;
    private String email;
    private double salary;

    public Employee(String firstName,
                    String lastName,
                    String email,
                    double salary) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.salary = salary;
    }

    public Employee() {
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public double getSalary() {
        return salary;
    }
}