/* import java.util.Scanner;

public class Student {
    private String studentID;
    private String fullName;
    private String sex;
    private String birthDate;

    // Inner class for Course
    class Course {
        private String courseTitle;
        private String courseCode;
        private int creditHour;
        private double grade;

        public Course(String courseTitle, String courseCode, int creditHour, double grade) {
            this.courseTitle = courseTitle;
            this.courseCode = courseCode;
            this.creditHour = creditHour;
            this.grade = grade;
        }

        public int getCreditHour() {
            return creditHour;
        }

        public double getGrade() {
            return grade;
        }

        public void displayCourseInfo() {
            System.out.println("Course Title: " + courseTitle + ", Course Code: " + courseCode +
                    ", Credit Hour: " + creditHour + ", Grade: " + grade);
        }
    }

    private Course[] courses = new Course[5];

    public void acceptStudentDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Student ID: ");
        studentID = sc.nextLine();
        System.out.println("Enter Full Name: ");
        fullName = sc.nextLine();
        System.out.println("Enter Sex: ");
        sex = sc.nextLine();
        System.out.println("Enter Birth Date (YYYY-MM-DD): ");
        birthDate = sc.nextLine();
    }

    public void acceptCourseDetails() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            System.out.println("Enter details for Course " + (i + 1) + ":");
            System.out.println("Course Title: ");
            String courseTitle = sc.nextLine();
            System.out.println("Course Code: ");
            String courseCode = sc.nextLine();
            System.out.println("Credit Hour: ");
            int creditHour = sc.nextInt();
            System.out.println("Grade: ");
            double grade = sc.nextDouble();
            sc.nextLine(); // Consume the newline character
            courses[i] = new Course(courseTitle, courseCode, creditHour, grade);
        }
    }

    public double calculateGPA() {
        double totalGradePoints = 0;
        int totalCreditHours = 0;

        for (Course course : courses) {
            totalGradePoints += course.getGrade() * course.getCreditHour();
            totalCreditHours += course.getCreditHour();
        }

        return totalGradePoints / totalCreditHours;
    }

    public void displayGradeReport() {
        System.out.println("\nGrade Report");
        System.out.println("Student ID: " + studentID);
        System.out.println("Full Name: " + fullName);
        System.out.println("Sex: " + sex);
        System.out.println("Birth Date: " + birthDate);
        System.out.println("\nCourses:");
        System.out.println("Course Title, Course Code, Credit Hour, Grade");
        for (Course course : courses) {
            course.displayCourseInfo();
        }
        System.out.println("\nGPA: " + calculateGPA());
    }

    public static void main(String[] args) {
        Student student = new Student();
        student.acceptStudentDetails();
        student.acceptCourseDetails();
        student.displayGradeReport();
    }
}
*/