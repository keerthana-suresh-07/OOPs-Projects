package project002;

public class Manager extends Employee {

    // Auto Employee ID
    private static int counter = 101;

    private String employeeId;

    // Existing Fields
    private String department;
    private double bonus;

    // New Features
    private String projectName;
    private int teamSize;
    private String workMode;

    private int completedTasks;
    private int pendingTasks;

    private double tax;

    // Constructor
    public Manager(String firstName,
                   String lastName,
                   String email,
                   double salary,
                   String department,
                   double bonus,
                   String projectName,
                   int teamSize,
                   String workMode,
                   int completedTasks,
                   int pendingTasks,
                   double tax) {

        super(firstName,
                lastName,
                email,
                salary);

        this.employeeId =
                "EMP" + counter++;

        this.department =
                department;

        this.bonus = bonus;

        this.projectName =
                projectName;

        this.teamSize =
                teamSize;

        this.workMode =
                workMode;

        this.completedTasks =
                completedTasks;

        this.pendingTasks =
                pendingTasks;

        this.tax = tax;
    }

    // Net Salary Calculation
    public double calculateNetSalary() {

        return (getSalary()
                + bonus)
                - tax;
    }

    @Override
    public String toString() {

        return "\n==================================="

                + "\nEmployee ID     : "
                + employeeId

                + "\nManager Name    : "
                + getFirstName()
                + " "
                + getLastName()

                + "\nEmail           : "
                + getEmail()

                + "\nDepartment      : "
                + department

                + "\nProject Name    : "
                + projectName

                + "\nTeam Size       : "
                + teamSize

                + "\nWork Mode       : "
                + workMode

                + "\nCompleted Tasks : "
                + completedTasks

                + "\nPending Tasks   : "
                + pendingTasks

                + "\nBase Salary     : "
                + getSalary()

                + "\nBonus           : "
                + bonus

                + "\nTax             : "
                + tax

                + "\nNet Salary      : "
                + calculateNetSalary()

                + "\n===================================";
    }
}