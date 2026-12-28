package entity;

public class Student extends User {

    private final String studentID;
    private final String programme;

    public Student(String userID, String name, String email, String studentID, String programme) {

        super(userID, name, email);

        this.studentID = studentID;
        this.programme = programme;
    }

    public String getStudentID() { return studentID; }
    public String getProgramme() { return programme; }
}
