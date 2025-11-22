import java.util.ArrayList;
import java.util.Scanner;

/**
 * Complete TODO List Application in a Single File
 * 
 * This application demonstrates Object-Oriented Programming concepts
 * including encapsulation, classes, and objects.
 * 
 * Compilation: javac TodoListApp.java
 * Execution: java TodoListApp
 * 
 * @author Educational Project
 * @version 1.0
 */

// ============================================================================
// Task Class - Represents a single task
// ============================================================================
class Task {
    private String description;
    private boolean isCompleted;
    
    public Task(String description) {
        this.description = description;
        this.isCompleted = false;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public boolean isCompleted() {
        return isCompleted;
    }
    
    public void markAsCompleted() {
        this.isCompleted = true;
    }
    
    public void markAsIncomplete() {
        this.isCompleted = false;
    }
    
    @Override
    public String toString() {
        String status = isCompleted ? "[X]" : "[ ]";
        return status + " " + description;
    }
}

// ============================================================================
// TodoList Class - Manages collection of tasks
// ============================================================================
class TodoList {
    private ArrayList<Task> tasks;
    
    public TodoList() {
        tasks = new ArrayList<>();
    }
    
    public void addTask(String description) {
        Task newTask = new Task(description);
        tasks.add(newTask);
        System.out.println("✓ Task added successfully!");
    }
    
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("📝 No tasks in your list. Add some tasks to get started!");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          YOUR TASKS                    ║");
        System.out.println("╚════════════════════════════════════════╝");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
        System.out.println("──────────────────────────────────────────\n");
    }
    
    public void markTaskAsCompleted(int taskNumber) {
        if (taskNumber < 1 || taskNumber > tasks.size()) {
            System.out.println("❌ Invalid task number! Please enter a number between 1 and " + tasks.size());
            return;
        }
        
        Task task = tasks.get(taskNumber - 1);
        
        if (task.isCompleted()) {
            System.out.println("ℹ️  This task is already completed!");
        } else {
            task.markAsCompleted();
            System.out.println("✓ Task marked as completed!");
        }
    }
    
    public void deleteTask(int taskNumber) {
        if (taskNumber < 1 || taskNumber > tasks.size()) {
            System.out.println("❌ Invalid task number! Please enter a number between 1 and " + tasks.size());
            return;
        }
        
        tasks.remove(taskNumber - 1);
        System.out.println("🗑️  Task deleted successfully!");
    }
    
    public int getTaskCount() {
        return tasks.size();
    }
    
    public int getCompletedTaskCount() {
        int count = 0;
        for (Task task : tasks) {
            if (task.isCompleted()) {
                count++;
            }
        }
        return count;
    }
    
    public void displayStatistics() {
        int total = getTaskCount();
        int completed = getCompletedTaskCount();
        int remaining = total - completed;
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       TASK STATISTICS                  ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ Total Tasks:      " + String.format("%-20d", total) + "║");
        System.out.println("║ Completed:        " + String.format("%-20d", completed) + "║");
        System.out.println("║ Remaining:        " + String.format("%-20d", remaining) + "║");
        
        if (total > 0) {
            int percentage = (completed * 100) / total;
            System.out.println("║ Progress:         " + percentage + "%                  ║");
        }
        
        System.out.println("╚════════════════════════════════════════╝\n");
    }
}

// ============================================================================
// Main Class - Entry point and user interface
// ============================================================================
public class TodoListApp {
    
    private static Scanner scanner = new Scanner(System.in);
    private static TodoList todoList = new TodoList();
    
    public static void main(String[] args) {
        displayWelcomeBanner();
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            
            System.out.print("👉 Choose an option: ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("❌ Invalid input! Please enter a number.\n");
                scanner.next();
                continue;
            }
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            System.out.println();
            
            switch (choice) {
                case 1:
                    addTask();
                    break;
                    
                case 2:
                    todoList.viewTasks();
                    break;
                    
                case 3:
                    markTaskCompleted();
                    break;
                    
                case 4:
                    deleteTask();
                    break;
                    
                case 5:
                    todoList.displayStatistics();
                    break;
                    
                case 6:
                    displayHelp();
                    break;
                    
                case 7:
                    running = false;
                    displayGoodbyeMessage();
                    break;
                    
                default:
                    System.out.println("❌ Invalid option! Please choose between 1 and 7.\n");
            }
            
            if (running && choice >= 1 && choice <= 6) {
                System.out.print("Press Enter to continue...");
                scanner.nextLine();
                clearScreen();
            }
        }
        
        scanner.close();
    }
    
    private static void displayWelcomeBanner() {
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║                                                  ║");
        System.out.println("║         📝 TODO LIST APPLICATION 📝              ║");
        System.out.println("║                                                  ║");
        System.out.println("║        Organize Your Tasks Efficiently!          ║");
        System.out.println("║                                                  ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();
    }
    
    private static void displayMenu() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║           MAIN MENU                    ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 1. ➕ Add New Task                     ║");
        System.out.println("║ 2. 📋 View All Tasks                   ║");
        System.out.println("║ 3. ✅ Mark Task as Completed           ║");
        System.out.println("║ 4. 🗑️  Delete Task                     ║");
        System.out.println("║ 5. 📊 View Statistics                  ║");
        System.out.println("║ 6. ❓ Help                             ║");
        System.out.println("║ 7. 🚪 Exit                             ║");
        System.out.println("╚════════════════════════════════════════╝");
    }
    
    private static void addTask() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║         ADD NEW TASK                   ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Enter task description: ");
        String description = scanner.nextLine().trim();
        
        if (description.isEmpty()) {
            System.out.println("❌ Task description cannot be empty!\n");
            return;
        }
        
        if (description.length() > 100) {
            System.out.println("❌ Task description too long! Maximum 100 characters.\n");
            return;
        }
        
        todoList.addTask(description);
        System.out.println();
    }
    
    private static void markTaskCompleted() {
        if (todoList.getTaskCount() == 0) {
            System.out.println("📝 No tasks to mark as completed!\n");
            return;
        }
        
        todoList.viewTasks();
        System.out.print("Enter task number to mark as completed: ");
        
        if (!scanner.hasNextInt()) {
            System.out.println("❌ Invalid input! Please enter a task number.\n");
            scanner.next();
            return;
        }
        
        int taskNumber = scanner.nextInt();
        scanner.nextLine();
        
        todoList.markTaskAsCompleted(taskNumber);
        System.out.println();
    }
    
    private static void deleteTask() {
        if (todoList.getTaskCount() == 0) {
            System.out.println("📝 No tasks to delete!\n");
            return;
        }
        
        todoList.viewTasks();
        System.out.print("Enter task number to delete: ");
        
        if (!scanner.hasNextInt()) {
            System.out.println("❌ Invalid input! Please enter a task number.\n");
            scanner.next();
            return;
        }
        
        int taskNumber = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Are you sure you want to delete this task? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("y") || confirm.equals("yes")) {
            todoList.deleteTask(taskNumber);
        } else {
            System.out.println("ℹ️  Deletion cancelled.\n");
        }
    }
    
    private static void displayHelp() {
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║                   HELP GUIDE                       ║");
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.println("║                                                    ║");
        System.out.println("║  📝 HOW TO USE THIS APPLICATION:                   ║");
        System.out.println("║                                                    ║");
        System.out.println("║  1️⃣  Add Task: Create a new task with description  ║");
        System.out.println("║  2️⃣  View Tasks: See all your tasks and status     ║");
        System.out.println("║  3️⃣  Mark Complete: Check off finished tasks       ║");
        System.out.println("║  4️⃣  Delete Task: Remove tasks you no longer need  ║");
        System.out.println("║  5️⃣  Statistics: View your progress               ║");
        System.out.println("║                                                    ║");
        System.out.println("║  💡 TIPS:                                          ║");
        System.out.println("║  • Keep task descriptions clear and concise        ║");
        System.out.println("║  • Review your tasks daily                         ║");
        System.out.println("║  • Mark tasks complete as you finish them          ║");
        System.out.println("║  • Delete completed tasks to stay organized        ║");
        System.out.println("║                                                    ║");
        System.out.println("║  📖 TASK STATUS SYMBOLS:                           ║");
        System.out.println("║  [ ] - Task not completed                          ║");
        System.out.println("║  [X] - Task completed                              ║");
        System.out.println("║                                                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
    }
    
    private static void displayGoodbyeMessage() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║                                        ║");
        System.out.println("║   Thank you for using TODO List App!   ║");
        System.out.println("║                                        ║");
        System.out.println("║         Stay Productive! 🚀            ║");
        System.out.println("║                                        ║");
        System.out.println("╚════════════════════════════════════════╝\n");
    }
    
    private static void clearScreen() {
        // Simple screen clearing for better UX
        // Works on most terminals
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // If clearing doesn't work, just print blank lines
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
}