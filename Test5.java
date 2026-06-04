import java.util.LinkedHashMap;
import java.util.Map;

public class Test5 {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> products = new LinkedHashMap<>();

        products.put(101, "Laptop");
        products.put(102, "Mouse");
        products.put(103, "Keyboard");

        System.out.println("Products:");
        for (Map.Entry<Integer, String> entry : products.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        products.remove(102);

        System.out.println("\nAfter Removing Product 102:");
        for (Map.Entry<Integer, String> entry : products.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
