package models;

public class ClassRoom {
	private int id;
    private String label;
    private int capacity;
    
    public ClassRoom() {
		
	}
    public ClassRoom(int id,String label,int capacity) {
		this.id = id;
		this.label = label;
		this.capacity = capacity;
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
    
    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    
    @Override
    public String toString() {
        return "ClassRoom{" +
                "id=" + id +
                ", label='" + label + '\'' +
                ", capacity='" + capacity+ '\'' + 
                '}';
    }
}
