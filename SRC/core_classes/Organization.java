public class Organization {
    private int organizationId;
    private String organizationName;
    private String organizationType;

    public Organization(int organizationId, String organizationName, String organizationType) {
        this.organizationId = organizationId;
        this.organizationName = organizationName;
        this.organizationType = organizationType;
    }

    public int getOrganizationId() { return organizationId; }
    public String getOrganizationName() { return organizationName; }
    public String getOrganizationType() { return organizationType; }

    public void viewElection() {
        System.out.println("Viewing the elections of " + organizationName);
    }
}
