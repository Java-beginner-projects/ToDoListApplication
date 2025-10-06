package ToDoListApplication;
import java.text.SimpleDateFormat;
import java.util.*;
public class TodolistApplication {
	
	public static String userChoice(int choice, ArrayList<String> taskNames, ArrayList<Date> taskDeadlines, Scanner scanner) {
		if(choice==1) {
			System.out.print("Enter task name: ");
			String taskName = scanner.nextLine();
			System.out.print("Enter deadLine (DD-MM-YYYY): ");
			String deadline = scanner.nextLine();
			addTask(taskNames, taskDeadlines, taskName, deadline);
			return null;
		}
		else if(choice == 2) {
			System.out.print("Enter task number to delete: ");
			int taskNumber = Integer.parseInt(scanner.nextLine());
			deleteTask(taskNames, taskDeadlines, taskNumber);
			return null;
		}
		else if(choice == 3) {
			displayTasks(taskNames, taskDeadlines);
			return null;
		}
		else if(choice == 4) {
			return "Exiting application, Goodbye!";
		}
		else {
			System.out.println("Invalid choice!");
			return null;
		}
	}
	
	public static void deleteTask(ArrayList<String> taskNames, ArrayList<Date> taskDeadlines, int taskNumber) {
		int taskIndex = taskNumber - 1;
		if(taskIndex>=0 && taskIndex<taskNames.size()) {
			String removedTask = taskNames.remove(taskIndex);
			taskDeadlines.remove(taskIndex);
			System.out.println("Task '"+removedTask+"' deleted successfully!\n");
		}else {
			System.out.println("Invalid task number!\n");
		}
	}
	public static Date validateDate(String deadline) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		dateFormat.setLenient(false);
		try {
			Date date = dateFormat.parse(deadline);
			return date;
		}
		catch(Exception e) {
			System.out.println("Invalid date format! Please enter the deadline in DD-MM-YYYY format.");
			return null;
		}
	}
	public static void addTask(ArrayList<String> taskNames, ArrayList<Date> taskDeadlines, String taskName, String deadline) {
		Date deadlineDate = validateDate(deadline);
		if(deadlineDate!=null) {
			taskNames.add(taskName);
			taskDeadlines.add(deadlineDate);
		System.out.println("Task added successfully");
		}
	}
	public static void displayTasks(ArrayList<String> taskNames, ArrayList<Date> taskDeadlines) {
		if(taskNames.isEmpty()) {
			System.out.println("No Tasks available.");
			return;
		}
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		System.out.println("\nYour Tasks:");
		
		for(int i = 0;i<taskNames.size();i++) {
			String formatedDeadline = dateFormat.format(taskDeadlines.get(i));
			System.out.println((i+1)+". "+taskNames.get(i)+" - Deadline: "+formatedDeadline);
		}
		System.out.println();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> taskNames = new ArrayList<>();
		ArrayList<Date> taskDeadlines = new ArrayList<>();
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Welcome to the To-Do List Application!");
		while(true) {
			System.out.println("Choose one operation:");
			System.out.println("1. Add Task");
			System.out.println("2. Delete Task");
			System.out.println("3. Display Tasks");
			System.out.println("4. Exit");
			
			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(scanner.nextLine());
			String value = userChoice(choice, taskNames, taskDeadlines, scanner);
			if("Exiting application, Goodbye!".equals(value)) {
				System.out.println(value);
				break;
			}
			}
		scanner.close();

	}

}
