import java.util.*;

public class RecommendationEngine {

    public List<Item> recommend(User user, List<Item> items) {

        Map<Item, Integer> scores = new HashMap<>();

        for (Item item : items) {

            int score = 0;

            for (String interest : user.getInterests()) {

                for (String tag : item.getTags()) {

                    if (interest.equalsIgnoreCase(tag)) {
                        score++;
                    }
                }
            }

            scores.put(item, score);
        }

        List<Map.Entry<Item, Integer>> sorted =
                new ArrayList<>(scores.entrySet());

        sorted.sort((a, b) -> b.getValue() - a.getValue());

        List<Item> recommendations = new ArrayList<>();

        for (Map.Entry<Item, Integer> entry : sorted) {

            if (entry.getValue() > 0) {
                recommendations.add(entry.getKey());
            }
        }

        return recommendations;
    }
}