package project003;

public class Manager extends Employee {

    private String department;
    private double bonus;

    // New Features
    private int completedTasks;
    private int totalTasks;
    private double performanceRating;

    // Constructor
    public Manager(String firstName,
                   String lastName,
                   String email,
                   double salary,
                   int experienceYears,
                   String employeeStatus,
                   int leaveCount,
                   String joiningDate,
                   String department,
                   double bonus,
                   int completedTasks,
                   int totalTasks,
                   double performanceRating) {

        super(firstName,
                lastName,
                email,
                salary,
                experienceYears,
                employeeStatus,
                leaveCount,
                joiningDate);

        this.department = department;
        this.bonus = bonus;

        this.completedTasks = completedTasks;
        this.totalTasks = totalTasks;

        this.performanceRating = performanceRating;
    }

    // Productivity Calculation
    public double calculateProductivity() {

        return ((double) completedTasks
                / totalTasks) * 100;
    }

    // Promotion Eligibility
    public String getPromotionEligibility() {

        if (performanceRating >= 4.5
                && getExperienceYears() >= 5) {

            return "Eligible";
        }

        return "Not Eligible";
    }

    public String getDepartment() {
        return department;
    }

    public double getBonus() {
        return bonus;
    }

    public double getPerformanceRating() {
        return performanceRating;
    }

    @Override
    public String toString() {

        return "\n==================================="

                + "\nManager Name       : "
                + getFirstName()
                + " "
                + getLastName()

                + "\nEmail              : "
                + getEmail()

                + "\nDepartment         : "
                + department

                + "\nSalary             : "
                + getSalary()

                + "\nBonus              : "
                + bonus

                + "\nExperience         : "
                + getExperienceYears()
                + " Years"

                + "\nEmployee Status    : "
                + getEmployeeStatus()

                + "\nLeave Count        : "
                + getLeaveCount()

                + "\nJoining Date       : "
                + getJoiningDate()

                + "\nCompleted Tasks    : "
                + completedTasks

                + "\nTotal Tasks        : "
                + totalTasks

                + "\nProductivity       : "
                + calculateProductivity()
                + "%"

                + "\nPerformance Rating : "
                + performanceRating

                + "\nPromotion Status   : "
                + getPromotionEligibility()

                + "\n===================================";
    }
}
