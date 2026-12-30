
package entity;

import java.time.LocalDate;

public class Placement {

    // Attributes
    private final String placementID;
    private final String applicationID;
    private final String studentID;
    private final String opportunityID;
    private final LocalDate placementDate;
    private final String status;


    public Placement(String placementID, String applicationID, String studentID, String opportunityID, LocalDate placementDate) {

        this.placementID = placementID;
        this.applicationID = applicationID;
        this.studentID = studentID;
        this.opportunityID = opportunityID;
        this.placementDate = placementDate;
        this.status = "APPROVED";
    }

    public String getPlacementID() { return placementID; }

    public String getApplicationID() { return applicationID; }

    public String getStudentID() { return studentID; }

    public String getOpportunityID() { return opportunityID; }

    public LocalDate getPlacementDate() { return placementDate; }

    public String getStatus() { return status; }


}
