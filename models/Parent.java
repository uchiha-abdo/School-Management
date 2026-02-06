package models;

import java.util.Date;
import java.util.List;

import enums.Gender;

public class Parent extends Person{
	private Speciality speciality;
    private List<Student> students;
    
    public Parent() {
		
	}
	public Parent(int id,String firstName,String lastName,Date birthDate,String phone,String address,Gender gender,String cin,String email,Speciality speciality,List<Student> students) {
		super(id,firstName,lastName,birthDate,phone,address,gender,cin,email);
		this.speciality = speciality;
		this.students = students;
	}
	
	public Speciality getSpeciality() {
        return speciality;
    }
    public void setSpeciality(Speciality speciality) {
        this.speciality = speciality;
    }
    
    public List<Student> getStudents() {
        return students;
    }
    public void setStudents(List<Student> students) {
        this.students = students;
    }
    
    @Override
    public String toString() {
        return """
                ┌───────────────────────────┐
                │ 🎓 Parent BADGE           │
                ├───────────────────────────┤
                │ 🆔 ID        : %d
                │ 👤 Name      : %s %s
                │ 📧 Email     : %s
                │ 🏫 students    : %s
                └───────────────────────────┘
                """.formatted(
                        getId(),
                        getFirstName(),
                        getLastName(),
                        getEmail(),
                        getStudents()
                    );
        }
}
