public class ElectionDateRule {

    public boolean isElectionOpen(Election election) {
        if (election == null) {
            return false;
        }

        return election.checkEligibility();
    }

    public String getRuleMessage() {
        return "Election is not open for voting today.";
    }
}
