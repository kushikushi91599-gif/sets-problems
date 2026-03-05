import java.util.LinkedHashSet;

public class BookList {
    public static void main(String[] args) {
        // Create a LinkedHashSet to store book titles
        LinkedHashSet<String> books = new LinkedHashSet<>();

        // Add 5 book names (with a duplicate)
        books.add("The Great Gatsby");
        books.add("To Kill a Mockingbird");
        books.add("1984");
        books.add("Pride and Prejudice");
        books.add("1984"); // duplicate, will be ignored

        // Print unique book titles in the same order they were inserted
        System.out.println("Unique Book Titles: " + books);
    }
}