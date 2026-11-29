public class Student {
    private int studentId;
    private String schoolId;
    private String studentName;
    private String schoolEmail;
    private String course;
    private Boolean hasVoted;

    public Student(int studentId, String schoolId, String studentName,
                   String schoolEmail, String course, Boolean hasVoted) {
        this.studentId = studentId;
        this.schoolId = schoolId;
        this.studentName = studentName;
        this.schoolEmail = schoolEmail;
        this.course = course;
        this.hasVoted = hasVoted;
    }

    public int getStudentId() { return studentId; }
    public String getSchoolId() { return schoolId; }
    public String getStudentName() { return studentName; }
    public String getSchoolEmail() { return schoolEmail; }
    public String getCourse() { return course; }
    public Boolean getHasVoted() { return hasVoted; }

    public void selectOrganization() {
        System.out.println(studentName + " selected an organization.");
    }

    public void verifyEligibility() {
        if (hasVoted) {
            System.out.println(studentName + " is not eligible: already voted.");
        } else {
            System.out.println(studentName + " is eligible to vote.");
        }
    }

    public void enterCredential() {
        System.out.println(studentName + " entered the one-time credential.");
    }

    public void submitVote() {
        System.out.println(studentName + " submitted a vote.");
        hasVoted = true;
    }
}
