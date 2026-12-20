package todolist;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ToDoList todo = new ToDoList();
		Task task1 = new Task("SAT Prep", "30 mins of SAT Practice Problems");
		Task task2 = new Task("Read", "Read the Great Gatsby for 15 mins");
		todo.addTask(task1);
		todo.addTask(task2);
		System.out.println(todo.getTask(0).getName());
		todo.displayAll();
		todo.completeTask(0);
		todo.displayAll();
	}

}
