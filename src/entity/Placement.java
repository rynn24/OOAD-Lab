package entity;

public class Placement {
    private final String placementID;
    private final String studentName;
    private final String status; // e.g., "APPROVED", "PENDING"

    public Placement(String placementID, String studentName, String status) {
        this.placementID = placementID;
        this.studentName = studentName;
        this.status = status;
    }

    public String getPlacementID() { return placementID; }
    public String getStudentName() { return studentName; }
    public String getStatus() { return status; }
}
