package project004;

public class Student extends Person {

    private static int counter = 101;
    private String studentId;

    private int marks;
    private int totalMarks;
    private int attendance;

    public Student(String name,
                   int age,
                   int marks,
                   int totalMarks,
                   int attendance) {

        super(name, age);

        this.studentId = "ST" + counter++;
        this.marks = marks;
        this.totalMarks = totalMarks;
        this.attendance = attendance;
    }

    // POLYMORPHISM METHODS
    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public double calculatePerformance() {
        return ((double) marks / totalMarks) * 100;
    }

    @Override
    public String getGrade() {

        double p = calculatePerformance();

        if (p >= 90) return "A";
        else if (p >= 75) return "B";
        else if (p >= 50) return "C";
        else return "Fail";
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public String toString() {

        return "\n========================="
                + "\nRole        : " + getRole()
                + "\nStudent ID  : " + studentId
                + "\nName        : " + getName()
                + "\nAge         : " + getAge()
                + "\nMarks       : " + marks
                + "\nPerformance : " + calculatePerformance()
                + "\nGrade       : " + getGrade()
                + "\nAttendance  : " + attendance + "%"
                + "\n=========================";
    }
}