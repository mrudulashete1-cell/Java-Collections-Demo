import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;

public class CollectionsDemo {

    public static void main(String[] args) {

        // ---------------- ARRAYLIST ----------------
        System.out.println("ARRAYLIST EXAMPLE");

        ArrayList<String> students = new ArrayList<>();

        students.add("Mrudula");
        students.add("Rahul");
        students.add("Sneha");

        System.out.println("Student Names:");

        for(String name : students) {
            System.out.println(name);
        }

        // ---------------- HASHSET ----------------
        System.out.println("\nHASHSET EXAMPLE");

        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10); // Duplicate value

        System.out.println("Numbers in Set:");

        for(int num : numbers) {
            System.out.println(num);
        }

        // ---------------- HASHMAP ----------------
        System.out.println("\nHASHMAP EXAMPLE");

        HashMap<Integer, String> employees = new HashMap<>();

        employees.put(101, "Amit");
        employees.put(102, "Neha");
        employees.put(103, "Rohan");

        System.out.println("Employee Details:");

        for(Integer id : employees.keySet()) {
            System.out.println("ID: " + id + " Name: " + employees.get(id));
        }
    }
}