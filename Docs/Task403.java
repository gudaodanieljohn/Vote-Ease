import java.util.*;

/*
 * Task 4.03 - Add Capacity and Queue Logic
 * Capacity: each position has a candidate-slot limit (President/Vice President 3, others 4).
 * Queue   : 3 voting booths, a waiting line of 10, Officer students are served first,
 *           then by arrival order. A full slot or a full line is refused.
 *
 * Compile: javac Task403.java      Run: java Task403
 */
class SlotManager {
    private final Map<String, List<String>> candidates = new LinkedHashMap<>();

    static int limitFor(String position) {
        return (position.equals("President") || position.equals("Vice President")) ? 3 : 4;
    }
    // returns a message; the candidate is refused when the position is full
    public String addCandidate(String position, String name) {
        List<String> list = candidates.computeIfAbsent(position, k -> new ArrayList<>());
        if (list.contains(name)) return "REFUSED: " + name + " is already a candidate for " + position + ".";
        if (list.size() >= limitFor(position))
            return "REFUSED: " + position + " is full (" + list.size() + "/" + limitFor(position) + " slots).";
        list.add(name);
        return "Added " + name + " for " + position + " (" + list.size() + "/" + limitFor(position) + ").";
    }
}

class VotingQueue {
    static final int BOOTHS = 3;
    static final int MAX_WAITING = 10;

    private static class Entry {
        final String name; final int priority; final long order; boolean voting;
        Entry(String n, int p, long o) { name = n; priority = p; order = o; }
    }
    private final List<Entry> entries = new ArrayList<>();
    private long counter = 0;

    private List<Entry> waiting() {
        List<Entry> w = new ArrayList<>();
        for (Entry e : entries) if (!e.voting) w.add(e);
        w.sort((a, b) -> a.priority != b.priority ? Integer.compare(b.priority, a.priority) : Long.compare(a.order, b.order));
        return w;
    }
    private Entry find(String name) {
        for (Entry e : entries) if (e.name.equals(name)) return e;
        return null;
    }
    public int boothsInUse() { int n = 0; for (Entry e : entries) if (e.voting) n++; return n; }

    // false when the line is full; a student already in line keeps the place (edge case)
    public boolean join(String name, int priority) {
        if (find(name) != null) return true;
        if (waiting().size() >= MAX_WAITING) return false;
        entries.add(new Entry(name, priority, counter++));
        return true;
    }
    // true when the student now has a booth: a booth is free AND the student is first in line
    public boolean tryEnterBooth(String name) {
        Entry me = find(name);
        if (me == null) return false;
        if (me.voting) return true;
        if (boothsInUse() < BOOTHS && waiting().get(0) == me) { me.voting = true; return true; }
        return false;
    }
    public int positionOf(String name) {
        List<Entry> w = waiting();
        for (int i = 0; i < w.size(); i++) if (w.get(i).name.equals(name)) return i + 1;
        return 0;
    }
    public void leave(String name) { entries.removeIf(e -> e.name.equals(name)); }
}

public class Task403 {
    public static void main(String[] args) {
        System.out.println("--- Candidate slot limits ---");
        SlotManager slots = new SlotManager();
        for (String n : new String[]{"A", "B", "C", "D", "A"}) System.out.println(slots.addCandidate("President", n));
        for (String n : new String[]{"S1", "S2", "S3", "S4", "S5"}) System.out.println(slots.addCandidate("Secretary", n));

        System.out.println("--- Voting queue ---");
        VotingQueue q = new VotingQueue();
        for (String n : new String[]{"Ana", "Cai", "Dee"}) { q.join(n, 1); System.out.println(n + " booth: " + q.tryEnterBooth(n)); }
        q.join("Eve", 1);  q.join("Ben", 2);   // Ben is an officer and arrives after Eve
        System.out.println("Booths in use: " + q.boothsInUse() + "/" + VotingQueue.BOOTHS);
        System.out.println("Eve position: " + q.positionOf("Eve") + " | Ben (officer) position: " + q.positionOf("Ben"));
        q.leave("Ana");   // a booth is freed
        System.out.println("Eve gets booth first? " + q.tryEnterBooth("Eve"));
        System.out.println("Ben (officer) gets booth? " + q.tryEnterBooth("Ben"));
        System.out.println("Booths in use: " + q.boothsInUse() + "/" + VotingQueue.BOOTHS);

        VotingQueue full = new VotingQueue();
        for (int i = 1; i <= 3; i++) { full.join("V" + i, 1); full.tryEnterBooth("V" + i); }
        int refused = 0;
        for (int i = 1; i <= 11; i++) if (!full.join("W" + i, 1)) refused++;
        System.out.println("11 students try to wait, refused: " + refused + " (limit " + VotingQueue.MAX_WAITING + ")");
    }
}
