import java.util.*;

public class UniqueStudentIDs {
    public static void main(String[] args) {
        // List of student IDs with duplicates
        List<Integer> studentIDs = Arrays.asList(101, 102, 103, 101, 104, 102, 105);

        System.out.println("Original List (with duplicates): " + studentIDs);

        // Store IDs in a HashSet to remove duplicates
        HashSet<Integer> uniqueIDs = new HashSet<>(studentIDs);

        // Print unique student IDs
        System.out.println("Unique Student IDs: " + uniqueIDs);
    }
}