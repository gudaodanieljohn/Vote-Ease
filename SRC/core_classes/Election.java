import java.util.Date;

public class Election {
    private int electionId;
    private String electionName;
    private Date startDate;
    private Date endDate;
    private Double quorumPercentage;
    private String status;

    public Election(int electionId, String electionName, Date startDate,
                    Date endDate, Double quorumPercentage, String status) {
        this.electionId = electionId;
        this.electionName = electionName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.quorumPercentage = quorumPercentage;
        this.status = status;
    }

    public int getElectionId() { return electionId; }
    public String getElectionName() { return electionName; }
    public Date getStartDate() { return startDate; }
    public Date getEndDate() { return endDate; }
    public Double getQuorumPercentage() { return quorumPercentage; }
    public String getStatus() { return status; }

    public void checkEligibility() {
        System.out.println("Checking voter eligibility for " + electionName);
    }

    public void calculateParticipation() {
        System.out.println("Calculating participation for " + electionName);
    }

    public void checkQuorum() {
        System.out.println("Checking if quorum of " + quorumPercentage + "% is met.");
    }

    public void tallyVotes() {
        System.out.println("Tallying votes for " + electionName);
    }

    public void publishResults() {
        status = "Published";
        System.out.println("Results of " + electionName + " are published.");
    }
}
