package JAVAPROJECTS;

import java.util.*;
import java.text.SimpleDateFormat;

public class TODOLIST {

    // -------------------------------------------------------
    public static String userChoice(int choice,
                                    ArrayList<String> taskNames,
                                    ArrayList<Date> taskDeadlines,
                                    Scanner scanner) {

        if (choice == 1) {

            System.out.print("Enter task name: ");
            String taskName = scanner.nextLine();

            System.out.print("Enter deadline (DD-MM-YYYY): ");
            String deadline = scanner.nextLine();

            addTask(taskNames, taskDeadlines, taskName, deadline);

        } else if (choice == 2) {

            System.out.print("Enter task number to delete: ");
            int taskNumber = Integer.parseInt(scanner.nextLine());

            deleteTask(taskNames, taskDeadlines, taskNumber);

        } else if (choice == 3) {

            displayTasks(taskNames, taskDeadlines);

        } else if (choice == 4) {

            return "Exiting application. Goodbye!";

        } else {

            System.out.println("Invalid choice!\n");
        }

        return null;
    }

    // -------------------------------------------------------

    public static void deleteTask(ArrayList<String> taskNames,
                                  ArrayList<Date> taskDeadlines,
                                  int taskNumber) {

        int index = taskNumber - 1;

        if (index < 0 || index >= taskNames.size()) {
            System.out.println("Invalid task number!");
            return;
        }

        taskNames.remove(index);
        taskDeadlines.remove(index);

        System.out.println("Task with " + taskNumber + " number deleted successfully");
    }

    // -------------------------------------------------------

    public static Date validateDate(String deadline) {

        try {
            SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");

            format.setLenient(false);

            return format.parse(deadline);

        } catch (Exception e) {

            System.out.println("Invalid date format!");
            return null;
        }
    }

    // -------------------------------------------------------

    public static void addTask(ArrayList<String> taskNames,
                               ArrayList<Date> taskDeadlines,
                               String taskName,
                               String deadline) {

        Date date = validateDate(deadline);

        if (date == null) {
            return;
        }

        taskNames.add(taskName);
        taskDeadlines.add(date);

        System.out.println("Task " + taskName + " - " + deadline + " added successfully");
    }

    // -------------------------------------------------------

    public static void displayTasks(ArrayList<String> taskNames,
                                    ArrayList<Date> taskDeadlines) {

        if (taskNames.size() == 0) {

            System.out.println("No tasks available!");
            return;
        }

        SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");

        for (int i = 0; i < taskNames.size(); i++) {

            System.out.println(
                    (i + 1) + ". " +
                            taskNames.get(i) +
                            " | Deadline: " +
                            format.format(taskDeadlines.get(i))
            );
        }
    }

    // -------------------------------------------------------

    public static void main(String[] args) {

        ArrayList<String> taskNames = new ArrayList<>();
        ArrayList<Date> taskDeadlines = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the To-Do List Application!");

        while (true) {

            System.out.println("\nChoose one operation:");
            System.out.println("1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. Display Tasks");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            String value = userChoice(
                    choice,
                    taskNames,
                    taskDeadlines,
                    scanner
            );

            if ("Exiting application. Goodbye!".equals(value)) {

                System.out.println(value);
                break;
            }
        }

        scanner.close();
    }
}