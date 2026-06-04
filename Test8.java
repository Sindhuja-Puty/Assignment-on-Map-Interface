import java.util.Map;
import java.util.TreeMap;

public class Test8{
    public static void main(String[] args) {

        TreeMap<String, String> dictionary = new TreeMap<>();

        dictionary.put("Apple", "A fruit");
        dictionary.put("Book", "Collection of pages");
        dictionary.put("Computer", "Electronic device");
        dictionary.put("Dog", "Domestic animal");

        System.out.println("Dictionary Entries:");

        for (Map.Entry<String, String> entry : dictionary.entrySet()) {
            System.out.println(entry.getKey() + " : "
                    + entry.getValue());
        }
    }
}
