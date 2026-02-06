package models;

public class AcademicClass {
	private int id;
    private Level academicLevel;
    
    public AcademicClass() {
		
	}
    public AcademicClass(int id,Level academicLevel) {
		this.id = id;
		this.academicLevel = academicLevel;
	}
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    
    public Level getAcademicLevel() { 
        return academicLevel;
    }
    public void setFirstName(Level academicLevel) {
        this.academicLevel = academicLevel;
    }
    
    @Override
    public String toString() {
        return "AcademicClass{" +
                "id=" + id +
                ", academicLevel='" + academicLevel + '\'' +
                '}';
    }
}
