import java.io.*;
import java.util.*;

public class HabitTracker {

    static final String FILE_NAME = "data.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Habit Tracker ===");
            System.out.println("1. Add Habit");
            System.out.println("2. View Habits");
            System.out.println("3. Mark Habit Completed");
            System.out.println("4. Delete Habit");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addHabit(sc);
                case 2 -> viewHabits();
                case 3 -> completeHabit(sc);
                case 4 -> deleteHabit(sc);
                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void addHabit(Scanner sc) {
        System.out.print("Enter habit name: ");
        String habit = sc.nextLine();
        saveToFile(habit + " | Pending");
        System.out.println("Habit added!");
    }

    static void viewHabits() {
        List<String> habits = loadFromFile();
        if (habits.isEmpty()) {
            System.out.println("No habits found.");
            return;
        }

        System.out.println("\nYour Habits:");
        for (int i = 0; i < habits.size(); i++) {
            System.out.println((i + 1) + ". " + habits.get(i));
        }
    }

    static void completeHabit(Scanner sc) {
        List<String> habits = loadFromFile();
        viewHabits();
        if (habits.isEmpty()) return;

        System.out.print("Enter habit number to mark completed: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n < 1 || n > habits.size()) {
            System.out.println("Invalid number");
            return;
        }

        String updated = habits.get(n - 1).replace("Pending", "Completed");
        habits.set(n - 1, updated);
        writeAll(habits);
        System.out.println("Habit completed!");
    }

    static void deleteHabit(Scanner sc) {
        List<String> habits = loadFromFile();
        viewHabits();
        if (habits.isEmpty()) return;

        System.out.print("Enter habit number to delete: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n < 1 || n > habits.size()) {
            System.out.println("Invalid number");
            return;
        }

        habits.remove(n - 1);
        writeAll(habits);
        System.out.println("Habit deleted!");
    }

    static void saveToFile(String text) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(text + "\n");
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }

    static List<String> loadFromFile() {
        List<String> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) list.add(line);
        } catch (Exception ignored) {}
        return list;
    }

    static void writeAll(List<String> data) {
        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            for (String s : data) fw.write(s + "\n");
        } catch (Exception e) {
            System.out.println("Error writing data.");
        }
    }
}
