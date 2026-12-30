//will do some changes later
package entity;

import java.util.ArrayList;
import java.util.List;

public class Opportunity {

    private String opportunityID;
    private String position;
    private int capacity;
    private Company company;
    private List<Application> applications;

    public Opportunity(String opportunityID, Company company, String position, int capacity) {

        this.opportunityID = opportunityID;
        this.company = company;
        this.position = position;
        this.capacity = capacity;
        this.applications = new ArrayList<>();
    }

    public String getOpportunityID() { return opportunityID; }
    public String getPosition() { return position; }
    public int getCapacity() { return capacity; }
    public Company getCompany() { return company; }

    public void setCompany(Company company) {
        if (company != null) {
            this.company = company;
        }
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setCapacity(int capacity) {
        if (capacity >= 1) {
            this.capacity = capacity;
        }
    }

    public int getAvailableSlots() {
        int approvedCount = 0;

        for (Application app : applications) {
            if (app.getStatus() == ApplicationStatus.APPROVED) {
                approvedCount++;
            }
        }

        return Math.max(0, capacity - approvedCount);
    }

    public boolean isAvailable() {
        return getAvailableSlots() > 0;
    }

    public void addApplication(Application application) {
        applications.add(application);
    }
}
