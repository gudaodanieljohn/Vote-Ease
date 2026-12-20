import java.io.*;
import java.nio.file.*;
import java.util.*;

/*
 * Task 6.02 - Save and Load Data from a CSV File
 * The main records (students) are saved to data/students.csv and loaded again when the program starts.
 * A missing file is recreated; a damaged file is kept as .bak and replaced with a clean one;
 * damaged rows are skipped. A clear message is shown each time.
 *
 * Compile: javac Task602.java      Run: java Task602
 */
class CsvStore {
    private static final String HEADER = "studentId,schoolId,studentName,hasVoted";
    private static final int MIN_COLS = 4;
    private final Path file;
    CsvStore(String path) { file = Paths.get(path); }

    // Call once when the program starts.
    public void verify() throws IOException {
        Files.createDirectories(file.getParent());
        if (!Files.exists(file)) {
            Files.write(file, (HEADER + "\n").getBytes());
            System.out.println("[CSV] " + file.getFileName() + " was not found. A new empty file was created.");
            return;
        }
        List<String> lines;
        try { lines = Files.readAllLines(file); } catch (IOException e) { lines = new ArrayList<>(); }
        if (lines.isEmpty() || !lines.get(0).startsWith("studentId,")) {
            Path bak = file.resolveSibling(file.getFileName() + ".bak");
            Files.move(file, bak, StandardCopyOption.REPLACE_EXISTING);
            Files.write(file, (HEADER + "\n").getBytes());
            System.out.println("[CSV] " + file.getFileName() + " is damaged. Old copy kept as " + bak.getFileName() + "; a new file was created.");
        }
    }
    public void save(List<String[]> rows) throws IOException {
        List<String> out = new ArrayList<>();
        out.add(HEADER);
        for (String[] r : rows) out.add(String.join(",", r));
        Files.write(file, out);
        System.out.println("[CSV] Saved " + rows.size() + " record(s).");
    }
    public List<String[]> load() throws IOException {
        List<String[]> rows = new ArrayList<>();
        List<String> lines = Files.readAllLines(file);
        int bad = 0;
        for (int i = 1; i < lines.size(); i++) {
            if (lines.get(i).trim().isEmpty()) continue;
            String[] c = lines.get(i).split(",", -1);
            try {
                if (c.length < MIN_COLS) throw new NumberFormatException();
                Integer.parseInt(c[0].trim());
                rows.add(c);
            } catch (NumberFormatException e) { bad++; }
        }
        if (bad > 0) System.out.println("[CSV] " + bad + " damaged row(s) were skipped.");
        System.out.println("[CSV] Loaded " + rows.size() + " record(s).");
        return rows;
    }
}

public class Task602 {
    public static void main(String[] args) throws IOException {
        String path = "data/students.csv";
        Files.deleteIfExists(Paths.get(path));
        Files.deleteIfExists(Paths.get(path + ".bak"));

        System.out.println("=== Run 1: file missing, then save ===");
        CsvStore store = new CsvStore(path);
        store.verify();
        List<String[]> students = new ArrayList<>();
        students.add(new String[]{"1", "2024-001", "Ana Cruz", "false"});
        students.add(new String[]{"2", "2024-002", "Ben Lim", "true"});
        store.save(students);

        System.out.println("=== Run 2: new start, data is still there ===");
        CsvStore again = new CsvStore(path);
        again.verify();
        for (String[] r : again.load()) System.out.println("  " + String.join(" | ", r));

        System.out.println("=== Run 3: a damaged row ===");
        Files.write(Paths.get(path), "oops,row\n".getBytes(), StandardOpenOption.APPEND);
        new CsvStore(path).verify();
        new CsvStore(path).load();

        System.out.println("=== Run 4: damaged file ===");
        Files.write(Paths.get(path), "random text".getBytes());
        CsvStore fixed = new CsvStore(path);
        fixed.verify();
        fixed.load();
    }
}
