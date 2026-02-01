import java.util.ArrayList;
import java.util.Scanner;

public class MyTaskToDo {

    static ArrayList<String> tasks = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

    do {
        showMenu();
        choice = scanner.nextInt();
        scanner.nextLine(); 

    switch (choice) {
        case 1:
          addTask();
          break;
        case 2:
          viewTasks();
          break;
        case 3:
          updateTask();
          break;
        case 4:
          deleteTask();
          break;
        case 5:
        System.out.println("Exiting My Tasks To-Do. Goodbye!");
          break;
        default:
        System.out.println("Invalid choice. Please try again.");
   }
   
	}while (choice != 5);
}

    
    public static void showMenu() {
        System.out.println("");
        System.out.println("My Tasks To-Do!");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Update Task");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");
        System.out.println("");
        System.out.print("Enter your choice: ");
    }

    public static void addTask() {
        System.out.print("Enter new task: ");
        String task = scanner.nextLine();
        tasks.add(task);
        System.out.println("Task added successfully!");
}

    public static void viewTasks() {
        if (tasks.isEmpty()) {
			System.out.println("No tasks available.");
        }else{
            System.out.println("\nYour Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }
}


    public static void updateTask() {
      viewTasks();

		if (!tasks.isEmpty()) {
           System.out.print("Enter task number to update: ");
           int index = scanner.nextInt() - 1;
           scanner.nextLine(); 

			if (index >= 0 && index < tasks.size()) {
               System.out.print("Enter new task description: ");
               String newTask = scanner.nextLine();
               tasks.set(index, newTask);
               System.out.println("Task updated successfully!");
            }else {
               System.out.println("Invalid task number.");
        }
    }
}

    public static void deleteTask() {
        viewTasks();

        if (!tasks.isEmpty()) {
            System.out.print("Enter task number to delete: ");
            int index = scanner.nextInt() - 1;

            if (index >= 0 && index < tasks.size()) {
               tasks.remove(index);
               System.out.println("Task deleted successfully!");
            }else {
               System.out.println("Invalid task number.");
        }
      }
   }
}