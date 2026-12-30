package control;

import entity.Student;
import entity.Opportunity;
import entity.Application;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ApplicationController {

    // Use array first (maybe use csv file later)
    private List<Opportunity> opportunities;
    private List<Application> applications;

    public ApplicationController(List<Opportunity> opportunities, List<Application> applications) {

        this.opportunities = opportunities;
        this.applications = applications;
    }

    public List<Opportunity> getAvailableOpportunities() {

        List<Opportunity> availableOpportunities = new ArrayList<>();

        for (Opportunity opportunity : opportunities) {

            if (opportunity.isAvailable()) {
                availableOpportunities.add(opportunity);
            }
        }

        return availableOpportunities;
    }

    public Application submitApplication(Student student, Opportunity opportunity) {

        if (student == null || opportunity == null) {
            return null;
        }

        if (!opportunity.isAvailable()) {
            return null;
        }

        for (Application app : applications) {

            if (app.getStudent() != null && app.getOpportunity() != null && app.getStudent().getStudentID().equals(student.getStudentID()) && app.getOpportunity().getOpportunityID().equals(opportunity.getOpportunityID())) {

                return null;
            }
        }

        String applicationID = "APP-" + (applications.size() + 1);

        Application application = new Application(applicationID, LocalDate.now(), student, opportunity);

        applications.add(application);

        return application;
    }

    public List<Application> checkApplicationStatus(Student student) {

        List<Application> studentApplications = new ArrayList<>();

        if (student == null) {
            return studentApplications; 
        }

        for (Application app : applications) {

            if (app.getStudent() != null && app.getStudent().getStudentID().equals(student.getStudentID())) {

                studentApplications.add(app);
            }
        }

        return studentApplications;
    }
}
