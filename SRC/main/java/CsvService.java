public class CsvService {

    public CsvService() { }

    public void importStudents(String file) {
        System.out.println("Importing students from " + file);
    }

    public void validateRows() {
        System.out.println("Validating CSV rows.");
    }

    public void exportResults(int electionId) {
        System.out.println("Exporting results of election " + electionId + " to CSV.");
    }
}
