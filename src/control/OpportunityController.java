package control;

import entity.Application;
import entity.ApplicationStatus;
import entity.Company;
import entity.Opportunity;
import entity.Placement;
import java.util.ArrayList;
import java.util.List;

public class OpportunityController {
    private final List<Company> companies;
    private final List<Opportunity> opportunities;
    private final List<Placement> placements;

    public OpportunityController(
            List<Company> companies,
            List<Opportunity> opportunities,
            List<Placement> placements) {
        this.companies = companies;
        this.opportunities = opportunities;
        this.placements = placements;
    }

    public Company createOrUpdateCompany(String companyId, String name, String industry) {
        for (Company c : companies) {
            if (c.getCompanyId().equals(companyId)) {
                c.setName(name);
                c.setIndustry(industry);
                return c;
            }
        }
        Company created = new Company(companyId, name, industry);
        companies.add(created);
        return created;
    }

    public Opportunity createOrUpdateOpportunity(
            String opportunityId, String companyId, String position, int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1.");
        }
        for (Opportunity opp : opportunities) {
            if (opp.getOpportunityId().equals(opportunityId)) {
                opp.setCompanyId(companyId);
                opp.setPosition(position);
                opp.setCapacity(capacity);
                return opp;
            }
        }
        Opportunity created = new Opportunity(opportunityId, companyId, position, capacity);
        opportunities.add(created);
        return created;
    }

    public int getApprovedCountForOpportunity(String opportunityId) {
        int count = 0;
        for (Placement p : placements) {
            if (p.getOpportunityId().equals(opportunityId)) {
                count++;
            }
        }
        return count;
    }

    public boolean hasCapacity(Opportunity opportunity) {
        return getApprovedCountForOpportunity(opportunity.getOpportunityId()) < opportunity.getCapacity();
    }

    public List<Opportunity> getOpportunities() {
        return new ArrayList<>(opportunities);
    }

    public List<Company> getCompanies() {
        return new ArrayList<>(companies);
    }

    public boolean isPending(Application app) {
        return app.getStatus() == ApplicationStatus.PENDING;
    }
}