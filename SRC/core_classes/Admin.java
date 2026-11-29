public class Admin {
    private int adminId;
    private String username;
    private String password;

    public Admin(int adminId, String username, String password) {
        this.adminId = adminId;
        this.username = username;
        this.password = password;
    }

    public int getAdminId() { return adminId; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public void manageOrganizations() {
        System.out.println(username + " is managing organizations.");
    }

    public void manageCandidates() {
        System.out.println(username + " is managing candidates.");
    }

    public void scheduleElection() {
        System.out.println(username + " scheduled an election.");
    }

    public void viewResults() {
        System.out.println(username + " is viewing the election results.");
    }

    public void importStudentList() {
        System.out.println(username + " is importing the student list.");
    }

    public void exportResultsCsv() {
        System.out.println(username + " is exporting the results to CSV.");
    }
}
