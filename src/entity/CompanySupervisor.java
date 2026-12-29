package entity;

public class CompanySupervisor extends User {
    private final String companyName;

    public CompanySupervisor(String userID, String name, String email, String companyName) {
        super(userID, name, email);
        this.companyName = companyName;
    }

    public String getCompanyName() { return companyName; }
}