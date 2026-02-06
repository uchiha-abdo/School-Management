package models;

public class Level {
	private int id;
	private String label;
	
	public Level() {
		
	}
	public Level(int id,String label) {
		this.id = id;
		this.label =label;
	}
	
	public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    
    public String  geLabel() {
        return label;
    }
    public void setLabel(String label) {
        this.label = label;
    }
    
    @Override
    public String toString() {
        return "Level{" +
                "id=" + id +
                ",label='" + label + '\'' +
                '}';
    }
}
