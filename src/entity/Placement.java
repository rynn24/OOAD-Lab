package entity;

public class Placement {
    private final String placementID;
    private final String studentID;
    private final String status;

    public Placement(String placementID, String studentID, String status) {
        this.placementID = placementID;
        this.studentID = studentID;
        this.status = status;
    }

    public String getPlacementID() { return placementID; }
    public String getStudentID() { return studentID; }
    public String getStatus() { return status; }
}
