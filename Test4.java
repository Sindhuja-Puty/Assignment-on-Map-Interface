import java.util.HashMap;
import java.util.Map;

public class Test4 {
    public static void main(String[] args) {
        HashMap<Integer, Double> employees = new HashMap<>();

        employees.put(101, 50000.0);
        employees.put(102, 65000.0);
        employees.put(103, 75000.0);
        employees.put(104, 60000.0);

        System.out.println("Employee Records:");
        for (Map.Entry<Integer, Double> entry : employees.entrySet()) {
            System.out.println("ID: " + entry.getKey() +
                    ", Salary: " + entry.getValue());
        }

        int highestId = -1;
        double highestSalary = Double.MIN_VALUE;

        for (Map.Entry<Integer, Double> entry : employees.entrySet()) {
            if (entry.getValue() > highestSalary) {
                highestSalary = entry.getValue();
                highestId = entry.getKey();
            }
        }

        System.out.println("\nEmployee with Highest Salary:");
        System.out.println("ID: " + highestId +
                ", Salary: " + highestSalary);
    }
}
