import java.util.TreeSet;

public class StudentRollNumbers {
    public static void main(String[] args) {
        // Create a TreeSet to store roll numbers
        TreeSet<Integer> rollNumbers = new TreeSet<>();

        // Add roll numbers randomly
        rollNumbers.add(45);
        rollNumbers.add(12);
        rollNumbers.add(67);
        rollNumbers.add(23);
        rollNumbers.add(89);
        rollNumbers.add(12); // duplicate, will be ignored
        rollNumbers.add(34);

        // Print roll numbers in sorted order
        System.out.println("Sorted Student Roll Numbers: " + rollNumbers);
    }
}