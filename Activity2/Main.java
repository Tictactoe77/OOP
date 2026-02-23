public class Main {

    public static void main(String[] args) {

        // ---- Demonstrate Student Class ----
        System.out.println("Initial Total Students: " + Student.getTotalStudents());

        Student s1 = new Student(1, "Jowhan", "A.", "Reyes", "Male", "jowhan@email.com");
        Student s2 = new Student(2, "Maria", "B.", "Santos", "Female", "maria@email.com");
        Student s3 = new Student(3, "John", "C.", "Dela Cruz", "Male", "john@email.com");

        System.out.println("Total Students After Creation: " + Student.getTotalStudents());

        s1.displayStudentInfo();

        // ---- Demonstrate Course Class ----
        System.out.println("School Name: " + Course.getSchoolName());

        Course course = new Course("CS101", "Introduction to Programming");

        course.enrollStudent(s1);
        course.enrollStudent(s2);

        course.displayCourseInfo();
    }
}