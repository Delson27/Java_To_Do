package TO_DO_Application;
import java.util.ArrayList;
import java.util.Scanner;

class ToDoList{
    private ArrayList<String> tasks=new ArrayList<>();
    private ArrayList<Boolean> status=new ArrayList<>();  //to track completed tasks

    //method to add a task
    public void addTask(String t){
        tasks.add(t);
        status.add(false);  //By default task is not completed
        System.out.println("Task added successfully!");

    }

    //method to delete a task
    public void deleteTask(int index){
        if(index>=0 && index <tasks.size()){
            tasks.remove(index);
            status.remove(index);
            System.out.println("Task deleted successfully!");
        }
        else{
            System.out.println("Invalid index! Task not deleted.");
        }
    }

    //method to mark a task as complete
    public void markTaskComplete(int index){
        if(index>=0 && index<tasks.size()){
            status.set(index,true);
            System.out.println("Task marked as completed!");
        }
        else{
            System.out.println("Invalid index! Task not marked as completed.");
        }
    }

    //Method to display all tasks
    public void displayTasks(){
        if(tasks.isEmpty()){
            System.out.println("No tasks available.");
            return;
        }
        System.out.println("\n---To-Do-List---");
        for(int i=0;i<tasks.size();i++){
            String taskStatus=status.get(i) ? "[ Completed ]" : "[ Pending ]";
            System.out.println((i+1) + ". " +tasks.get(i) + " " + taskStatus);
        }

    }

}

public class to_do {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ToDoList todoList=new ToDoList();
        int choice=0;

        while(choice!=5){
            System.out.println("\n---To-Do List Menu---");
            System.out.println("1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. Display Tasks");
            System.out.println("4. Mark Task as Complete");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice=sc.nextInt();
            sc.nextLine(); // Consume newline character

            switch(choice){
                case 1:{  //Adding task
                    System.out.print("Enter the task: ");
                    String task=sc.nextLine();
                    todoList.addTask(task);
                    break;

                }

                case 2:{ //Deleting task
                    todoList.displayTasks();
                    System.out.print("Enter the task number to delete: ");
                    int deleteIndex=sc.nextInt() - 1;
                    todoList.deleteTask(deleteIndex);
                    break;  

                }

                case 3:{ //displaying tasks
                    todoList.displayTasks();
                    break;

                }
                
                case 4:{ //Marking task as complete
                    todoList.displayTasks();
                    System.out.print("Enter the task number to mark as complete: ");
                    int completeIndex=sc.nextInt() - 1;
                    todoList.markTaskComplete(completeIndex);
                    break;

                }
                
                case 5:{ //Exiting
                    System.out.println("Exiting the application. Goodbye!");
                    break;

                }

                default:
                     System.out.println("Invalid choice! Please try again.");
                     break;
            }

        }
        sc.close();


    }
    
}
