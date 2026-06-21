import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println(" SmartReco Recommendation System ");
        System.out.println("=================================");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("\nAvailable Interests:");
        System.out.println("java, spring, backend, ai, ml");
        System.out.println("python, data, analytics");
        System.out.println("html, css, javascript");

        System.out.print("\nEnter interests separated by comma: ");

        String input = scanner.nextLine();

        List<String> interests =
                Arrays.stream(input.split(","))
                        .map(String::trim)
                        .toList();

        User user = new User(name, interests);

        List<Item> items = DataLoader.loadItems();

        RecommendationEngine engine =
                new RecommendationEngine();

        List<Item> recommendations =
                engine.recommend(user, items);

        System.out.println("\nHello " + name + "!");
        System.out.println("\nRecommended for you:");

        if (recommendations.isEmpty()) {

            System.out.println("No recommendations found.");
        } else {

            int count = 1;

            for (Item item : recommendations) {

                System.out.println(count + ". " + item);

                count++;
            }
        }

        scanner.close();
    }
}