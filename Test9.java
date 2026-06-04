import java.util.Map;
import java.util.TreeMap;

public class Test9 {
    public static void main(String[] args) {

        TreeMap<Integer, String> employees = new TreeMap<>();

        employees.put(103, "Ravi");
        employees.put(101, "Amit");
        employees.put(104, "Neha");
        employees.put(102, "Priya");

        System.out.println("Employee Records (Sorted by ID):");

        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println(entry.getKey() + " : "
                    + entry.getValue());
        }
    }
}
