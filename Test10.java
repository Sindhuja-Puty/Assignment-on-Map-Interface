import java.util.Map;
import java.util.TreeMap;

public class Test10 {
    public static void main(String[] args) {

        TreeMap<Integer, Integer> students = new TreeMap<>();

        students.put(101, 85);
        students.put(102, 92);
        students.put(103, 76);
        students.put(104, 88);
        students.put(105, 95);

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        int sum = 0;

        System.out.println("Student Records:");

        for (Map.Entry<Integer, Integer> entry : students.entrySet()) {
            System.out.println("Roll No: " + entry.getKey()
                    + ", Marks: " + entry.getValue());

            int marks = entry.getValue();

            if (marks > highest)
                highest = marks;

            if (marks < lowest)
                lowest = marks;

            sum += marks;
        }

        double average = (double) sum / students.size();

        System.out.println("\nHighest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Average Marks: " + average);
    }
}
