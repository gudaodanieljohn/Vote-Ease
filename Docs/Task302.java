import java.util.*;

/*
 * Task 3.02 - Add the Subclasses that Override Behavior
 * Student -> RegularStudent, OfficerStudent   (override queue priority and type)
 * Candidate -> ExecutiveCandidate, OfficerCandidate (override slot limit and category)
 * Behavior differences live in overridden methods, not in type checks.
 *
 * Compile: javac Task302.java      Run: java Task302
 */
abstract class Student {
    private final int studentId;
    private final String studentName;
    Student(int id, String name) { studentId = id; studentName = name; }

    public abstract int getQueuePriority();   // higher number is served first
    public abstract String getStudentType();

    public static Student create(int id, String name, String type) {
        if ("OFFICER".equalsIgnoreCase(type)) return new OfficerStudent(id, name);
        return new RegularStudent(id, name);
    }
    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
}

class RegularStudent extends Student {
    RegularStudent(int id, String name) { super(id, name); }
    @Override public int getQueuePriority() { return 1; }
    @Override public String getStudentType() { return "REGULAR"; }
}

class OfficerStudent extends Student {
    OfficerStudent(int id, String name) { super(id, name); }
    @Override public int getQueuePriority() { return 2; }   // officers are served first
    @Override public String getStudentType() { return "OFFICER"; }
}

abstract class Candidate {
    static final String[] POSITIONS = {"President", "Vice President", "Secretary", "Auditor", "Treasurer"};
    private final int candidateId;
    private final String candidateName, position;
    Candidate(int id, String name, String position) { candidateId = id; candidateName = name; this.position = position; }

    public abstract int getSlotLimit();       // how many candidates the position allows
    public abstract String getCategory();

    public static Candidate create(int id, String name, String position) {
        for (String p : POSITIONS) {
            if (p.equalsIgnoreCase(position.trim())) {
                if (p.equals("President") || p.equals("Vice President")) return new ExecutiveCandidate(id, name, p);
                return new OfficerCandidate(id, name, p);
            }
        }
        throw new IllegalArgumentException("Unknown position: " + position);
    }
    public int getCandidateId() { return candidateId; }
    public String getCandidateName() { return candidateName; }
    public String getPosition() { return position; }
}

class ExecutiveCandidate extends Candidate {
    ExecutiveCandidate(int id, String name, String position) { super(id, name, position); }
    @Override public int getSlotLimit() { return 3; }
    @Override public String getCategory() { return "Executive"; }
}

class OfficerCandidate extends Candidate {
    OfficerCandidate(int id, String name, String position) { super(id, name, position); }
    @Override public int getSlotLimit() { return 4; }
    @Override public String getCategory() { return "Officer"; }
}

public class Task302 {
    public static void main(String[] args) {
        // main flow: every subclass is created and used through the base class
        List<Student> students = new ArrayList<>();
        students.add(Student.create(1, "Ana Cruz", "REGULAR"));
        students.add(Student.create(2, "Ben Lim", "OFFICER"));
        System.out.println("--- Students (overridden behavior) ---");
        for (Student s : students)
            System.out.println(s.getStudentName() + " | " + s.getStudentType() + " | queue priority " + s.getQueuePriority());

        List<Candidate> candidates = new ArrayList<>();
        candidates.add(Candidate.create(1, "Pres One", "President"));
        candidates.add(Candidate.create(2, "Sec One", "secretary"));
        System.out.println("--- Candidates (overridden behavior) ---");
        for (Candidate c : candidates)
            System.out.println(c.getCandidateName() + " | " + c.getPosition() + " | " + c.getCategory() + " | slot limit " + c.getSlotLimit());
    }
}
