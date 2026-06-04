import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Display All Students");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    students.put(id, name);
                    System.out.println("Student Added.");
                    break;

                case 2:
                    System.out.print("Enter Student ID to search: ");
                    id = sc.nextInt();
                    if (students.containsKey(id))
                        System.out.println("Student Name: " + students.get(id));
                    else
                        System.out.println("Student not found.");
                    break;

                case 3:
                    System.out.println("Student Records:");
                    for (Map.Entry<Integer, String> entry : students.entrySet()) {
                        System.out.println(entry.getKey() + " : " + entry.getValue());
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    id = sc.nextInt();
                    students.remove(id);
                    System.out.println("Record Deleted.");
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}