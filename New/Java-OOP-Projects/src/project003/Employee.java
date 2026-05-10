package project003;

public class Employee {

    private String firstName;
    private String lastName;
    private String email;
    private double salary;

    // New Features
    private int experienceYears;
    private String employeeStatus;
    private int leaveCount;
    private String joiningDate;

    // Constructor
    public Employee(String firstName,
                    String lastName,
                    String email,
                    double salary,
                    int experienceYears,
                    String employeeStatus,
                    int leaveCount,
                    String joiningDate) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.salary = salary;

        this.experienceYears = experienceYears;
        this.employeeStatus = employeeStatus;
        this.leaveCount = leaveCount;
        this.joiningDate = joiningDate;
    }

    // Getters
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

    public int getExperienceYears() {
        return experienceYears;
    }

    public String getEmployeeStatus() {
        return employeeStatus;
    }

    public int getLeaveCount() {
        return leaveCount;
    }

    public String getJoiningDate() {
        return joiningDate;
    }
}