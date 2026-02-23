public class Student {

    // Instance Fields
    int studentId;
    String firstName;
    String middleName;
    String lastName;
    String gender;
    String email;

    // Static Field
    static int totalStudents = 0;

    // Constructor
    public Student(int studentId, String firstName, String middleName,
                   String lastName, String gender, String email) {

        this.studentId = studentId;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.gender = gender;
        this.email = email;

        totalStudents++; // Increment every time a student is created
    }

    // Instance Method
    public void displayStudentInfo() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + firstName + " " + middleName + " " + lastName);
        System.out.println("Gender: " + gender);
        System.out.println("Email: " + email);
        System.out.println("----------------------------");
    }

    // Static Method
    public static int getTotalStudents() {
        return totalStudents;
    }
}