package models;

import java.util.List;

public class Group {
	private int id;
    private String label;
    private AcademicClass level;
    private int capacity;
    private List<Student> students;
    
    public Group() {
		
	}
    public Group(int id,String label,AcademicClass level,int capacity,List<Student> students) {
		this.id = id;
		this.label = label;
		this.level = level;
		this.capacity = capacity;
		this.students = students;
	}
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    
    public String getLabel() {
        return label;
    }
    public void setLabel(String label) {
        this.label = label;
    }
    
    public AcademicClass getLevel() {
        return level;
    }
    public void setLevel(AcademicClass level) {
        this.level = level;
    }
    
    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    
    public List<Student> getStudents() {
        return students;
    }
    public void setStudents(List<Student> students) {
        this.students = students;
    }
    
    @Override
    public String toString() {
        return "Group{" +
                "id=" + id +
                ", label='" + label + '\'' +
                ", level='" + level + '\'' +
                ", capacity='" + capacity+ '\'' +
                ", students='" + students + '\'' + 
                '}';
    }
}
