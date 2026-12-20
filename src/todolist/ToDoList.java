package todolist;
import java.util.ArrayList;

public class ToDoList {
	private ArrayList<Task> tasks;
	
	public ToDoList() {
		 tasks = new ArrayList<Task>();
	}
	// first change
	public void addTask(Task task) { 
		tasks.add(task);
	}
	public void removeTask(int index) {
		tasks.remove(index); 
	}
	public Task getTask(int index) {
		return tasks.get(index);
	}
	public int length() {
	    return tasks.size();
	}
	public void completeTask(int index) {
		tasks.get(index).markCompleted();
			
	}
	public void changeTaskName(int index,String change) {
		tasks.get(index).changeName(change);
			
	}
	public void changeTaskDesc(int index,String change) {
		tasks.get(index).changeDesc(change);
			
	}
	
	public void displayAll() {
		for (int i = 0; i < tasks.size(); i++) {
			String taskName = tasks.get(i).getName();
			String taskDesc = tasks.get(i).getDesc();
			boolean isCompleted = tasks.get(i).isCompleted();
			System.out.println((i+1) +". "+ taskName + ", "+ taskDesc + ", "+ isCompleted);
		}
		
	}
}
