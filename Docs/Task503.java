import java.util.*;

/*
 * Task 5.03 - Handle Errors with Exceptions
 * Invalid actions (full slot, duplicate, bad input, second vote, full line) throw a meaningful
 * exception. The menu catches them and shows a clear message, so the program never crashes.
 *
 * Compile: javac Task503.java      Run: java Task503
 */
class VoteEaseException extends Exception { VoteEaseException(String m) { super(m); } }
class InvalidInputException extends VoteEaseException { InvalidInputException(String m) { super(m); } }
class DuplicateEntryException extends VoteEaseException { DuplicateEntryException(String m) { super(m); } }
class DuplicateVoteException extends VoteEaseException { DuplicateVoteException(String m) { super(m); } }
class CapacityFullException extends VoteEaseException { CapacityFullException(String m) { super(m); } }
class QueueFullException extends CapacityFullException { QueueFullException(String m) { super(m); } }

class Election {
    private static final int SLOT_LIMIT = 2;
    private static final int MAX_WAITING = 2;
    private final List<String> candidates = new ArrayList<>();
    private final Set<String> voters = new HashSet<>();
    private final List<String> line = new ArrayList<>();

    public void addCandidate(String name) throws VoteEaseException {
        if (name == null || name.trim().isEmpty()) throw new InvalidInputException("Candidate name is required.");
        if (candidates.contains(name)) throw new DuplicateEntryException(name + " is already a candidate.");
        if (candidates.size() >= SLOT_LIMIT) throw new CapacityFullException("Slots are full (" + SLOT_LIMIT + "/" + SLOT_LIMIT + "). Candidate refused.");
        candidates.add(name);
    }
    public void vote(String studentId, String candidate) throws VoteEaseException {
        if (!candidates.contains(candidate)) throw new InvalidInputException("Invalid candidate: " + candidate);
        if (!voters.add(studentId)) throw new DuplicateVoteException("You have already submitted your votes.");
    }
    public void joinLine(String studentId) throws VoteEaseException {
        if (line.size() >= MAX_WAITING) throw new QueueFullException("The voting line is full (" + line.size() + "/" + MAX_WAITING + "). Try again later.");
        line.add(studentId);
    }
}

public class Task503 {
    static void run(Election e, String action, String a, String b) {
        try {
            switch (action) {
                case "candidate": e.addCandidate(a); System.out.println("OK: candidate added: " + a); break;
                case "vote": e.vote(a, b); System.out.println("OK: vote saved for " + a); break;
                case "line": e.joinLine(a); System.out.println("OK: " + a + " joined the line"); break;
                default: throw new InvalidInputException("Invalid choice: " + action);
            }
        } catch (VoteEaseException ex) {                  // meaningful message, no crash
            System.out.println("Error (" + ex.getClass().getSimpleName() + "): " + ex.getMessage());
        } catch (RuntimeException ex) {                   // anything unexpected also stays inside the menu
            System.out.println("Unexpected problem: " + ex.getMessage());
        }
    }
    public static void main(String[] args) {
        Election e = new Election();
        run(e, "candidate", "Ana", null);
        run(e, "candidate", "Ana", null);   // duplicate
        run(e, "candidate", "", null);      // bad input
        run(e, "candidate", "Ben", null);
        run(e, "candidate", "Cai", null);   // full slot
        run(e, "vote", "S1", "Ana");
        run(e, "vote", "S1", "Ben");        // second vote
        run(e, "vote", "S2", "Zed");        // bad candidate
        run(e, "line", "S1", null);
        run(e, "line", "S2", null);
        run(e, "line", "S3", null);         // full line
        run(e, "9", null, null);            // bad menu choice
        System.out.println("Program finished without crashing.");
    }
}
