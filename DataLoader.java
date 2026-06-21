import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataLoader {

    public static List<Item> loadItems() {

        List<Item> items = new ArrayList<>();

        items.add(new Item(
                "Java Programming",
                "Course",
                Arrays.asList("java", "coding", "backend")));

        items.add(new Item(
                "Machine Learning Basics",
                "Course",
                Arrays.asList("ai", "ml", "python")));

        items.add(new Item(
                "Spring Boot Masterclass",
                "Course",
                Arrays.asList("java", "spring", "backend")));

        items.add(new Item(
                "Data Science Essentials",
                "Course",
                Arrays.asList("python", "data", "analytics")));

        items.add(new Item(
                "Web Development",
                "Course",
                Arrays.asList("html", "css", "javascript")));

        return items;
    }
}