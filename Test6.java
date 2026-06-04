import java.util.LinkedHashMap;
import java.util.Map;

public class Test6 {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> history = new LinkedHashMap<>();

        history.put(1, "www.google.com");
        history.put(2, "www.github.com");
        history.put(3, "www.stackoverflow.com");
        history.put(4, "www.oracle.com");

        System.out.println("Browser History:");
        for (Map.Entry<Integer, String> entry : history.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
}
