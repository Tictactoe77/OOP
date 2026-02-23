public class Course {

    // Instance Fields
    String courseCode;
    String courseTitle;
    Student[] enrolledStudents;
    int enrollmentCount = 0;

    // Static Field
    static String schoolName = "My University";

    // Constructor
    public Course(String courseCode, String courseTitle) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.enrolledStudents = new Student[50];
    }

    // Instance Method: Enroll Student
    public void enrollStudent(Student student) {
        if (enrollmentCount < enrolledStudents.length) {
            enrolledStudents[enrollmentCount] = student;
            enrollmentCount++;
        } else {
            System.out.println("Course is full!");
        }
    }

    // Instance Method: Display Course Info
    public void displayCourseInfo() {
        System.out.println("School Name: " + schoolName);
        System.out.println("Course Code: " + courseCode);
        System.out.println("Course Title: " + courseTitle);
        System.out.println("Enrolled Students:");

        for (int i = 0; i < enrollmentCount; i++) {
            System.out.println("- " + enrolledStudents[i].firstName + " " +
                               enrolledStudents[i].lastName);
        }

        System.out.println("----------------------------");
    }

    // Static Method
    public static String getSchoolName() {
        return schoolName;
    }
}