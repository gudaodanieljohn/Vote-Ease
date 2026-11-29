public class Candidate {
    private int candidateId;
    private String candidateName;
    private String position;

    public Candidate(int candidateId, String candidateName, String position) {
        this.candidateId = candidateId;
        this.candidateName = candidateName;
        this.position = position;
    }

    public int getCandidateId() { return candidateId; }
    public String getCandidateName() { return candidateName; }
    public String getPosition() { return position; }

    public void updateCandidate() {
        System.out.println("Updating candidate " + candidateName + " (" + position + ")");
    }
}
