import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class ThreeSetsExample {
    public static void main(String[] args) {
        // HashSet: No order, duplicates removed
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Orange");
        hashSet.add("Banana"); // duplicate ignored

        System.out.println("HashSet (no order, unique): " + hashSet);

        // LinkedHashSet: Maintains insertion order, duplicates removed
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Apple");
        linkedHashSet.add("Banana");
        linkedHashSet.add("Orange");
        linkedHashSet.add("Banana"); // duplicate ignored

        System.out.println("LinkedHashSet (insertion order, unique): " + linkedHashSet);

        // TreeSet: Sorted order, duplicates removed
        TreeSet<String> treeSet = new TreeSet<>();
        treeSet.add("Apple");
        treeSet.add("Banana");
        treeSet.add("Orange");
        treeSet.add("Banana"); // duplicate ignored

        System.out.println("TreeSet (sorted order, unique): " + treeSet);
    }
}