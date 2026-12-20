package todolist;

public class Task {
	private String name;
	private String description;
	private boolean completed;
	public Task(String name, String desc) {
		this.name = name;
		this.description = desc;
		this.completed = false;
	}
	
	public String getName() {
		return this.name;
	}
	public String getDesc() {
		return this.description;
	}
	public boolean isCompleted() {
		return this.completed;
	}
	public void markCompleted() {
		this.completed = true;
	}
	public void changeDesc(String change) {
		this.description = change;
	}
	public void changeName(String change) {
		this.name = change;
	}
}
