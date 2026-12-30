package entity;

public class Company {

    private String companyID;
    private String companyName;
    private String industry;

    public Company(String companyID, String companyName, String industry) {

        this.companyID = companyID;
        this.companyName = companyName;
        this.industry = industry;
    }

    public String getCompanyID() { return companyID; }
    public String getCompanyName() { return companyName; }
    public String getIndustry() { return industry; }

    public void setCompanyName(String companyName) {

        if (companyName != null && !companyName.trim().isEmpty()) {
            this.companyName = companyName;
        }
    }

    public void setIndustry(String industry) {

        if (industry != null && !industry.trim().isEmpty()) {
            this.industry = industry;
        }
    }

}
