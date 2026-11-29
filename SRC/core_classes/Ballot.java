public class Ballot {
    private int ballotId;
    private int selectedCandidateId;
    private Boolean isAbstain;

    public Ballot(int ballotId, int selectedCandidateId, Boolean isAbstain) {
        this.ballotId = ballotId;
        this.selectedCandidateId = selectedCandidateId;
        this.isAbstain = isAbstain;
    }

    public int getBallotId() { return ballotId; }
    public int getSelectedCandidateId() { return selectedCandidateId; }
    public Boolean getIsAbstain() { return isAbstain; }

    public void submitBallot() {
        if (isAbstain) {
            System.out.println("Ballot " + ballotId + " submitted: abstain.");
        } else {
            System.out.println("Ballot " + ballotId + " submitted for candidate " + selectedCandidateId);
        }
    }
}
