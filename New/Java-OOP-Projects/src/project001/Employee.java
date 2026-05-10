package project001;

public class Employee {

    // Static variable for auto-generating employee IDs
    private static int counter = 101;

    private String employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String department;
    private double salary;
    private double performanceRating;

    // Attendance details
    private int presentDays;
    private int absentDays;
    private int leaveCount;

    // Constructor
    public Employee(String firstName, String lastName, String email,
                    String department, double salary,
                    double performanceRating,
                    int presentDays, int absentDays, int leaveCount) {

        this.employeeId = "EMP" + counter++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.performanceRating = performanceRating;
        this.presentDays = presentDays;
        this.absentDays = absentDays;
        this.leaveCount = leaveCount;
    }

    // Getters
    public String getEmployeeId() {
        return employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public double getPerformanceRating() {
        return performanceRating;
    }

    // Salary hike feature
    public void applySalaryHike(double percentage) {
        salary = salary + (salary * percentage / 100);
    }

    // Bonus calculation based on rating
    public double calculateBonus() {

        if (performanceRating >= 4.5) {
            return salary * 0.20;
        } else if (performanceRating >= 4.0) {
            return salary * 0.10;
        } else {
            return salary * 0.05;
        }
    }

    // Display employee details
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("\n====================================\n");
        sb.append("Employee ID      : ").append(employeeId).append("\n");
        sb.append("Employee Name    : ")
          .append(firstName).append(" ")
          .append(lastName).append("\n");

        sb.append("Email            : ").append(email).append("\n");
        sb.append("Department       : ").append(department).append("\n");
        sb.append("Salary           : $")
          .append(String.format("%.2f", salary)).append("\n");

        sb.append("Performance Rate : ")
          .append(performanceRating).append("/5\n");

        sb.append("Bonus Amount     : $")
          .append(String.format("%.2f", calculateBonus())).append("\n");

        sb.append("Present Days     : ").append(presentDays).append("\n");
        sb.append("Absent Days      : ").append(absentDays).append("\n");
        sb.append("Leave Count      : ").append(leaveCount).append("\n");

        sb.append("====================================\n");

        return sb.toString();
    }
}