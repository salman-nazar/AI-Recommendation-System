
import java.util.List;

public class Item {

    private String name;
    private String category;
    private List<String> tags;

    public Item(String name, String category, List<String> tags) {
        this.name = name;
        this.category = category;
        this.tags = tags;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public List<String> getTags() {
        return tags;
    }

    @Override
    public String toString() {
        return name + " (" + category + ")";
    }
}