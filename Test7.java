import java.util.LinkedHashMap;
import java.util.Map;

public class Test7 {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> attendance = new LinkedHashMap<>();

        attendance.put(1, "Present");
        attendance.put(2, "Absent");
        attendance.put(3, "Present");
        attendance.put(4, "Present");

        System.out.println("Attendance Records:");

        for (Map.Entry<Integer, String> entry : attendance.entrySet()) {
            System.out.println("Roll No: " + entry.getKey()
                    + " - " + entry.getValue());
        }
    }
}
