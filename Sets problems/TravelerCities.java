import java.util.HashSet;

public class TravelerCities {
    public static void main(String[] args) {
        // Create a HashSet to store city names
        HashSet<String> citiesVisited = new HashSet<>();

        // Add 6 city names (with some duplicates)
        citiesVisited.add("Paris");
        citiesVisited.add("London");
        citiesVisited.add("New York");
        citiesVisited.add("Tokyo");
        citiesVisited.add("London");   // duplicate
        citiesVisited.add("Sydney");

        // Print the unique cities
        System.out.println("Unique Cities Visited: " + citiesVisited);
    }
}