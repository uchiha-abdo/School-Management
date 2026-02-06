package models;

import java.util.Date;
import java.util.List;

import enums.Gender;

public class Teacher extends Person{
	private List<Subject> subjects;
    private Date hireDate;
    
    public Teacher() {
		
	}
	public Teacher(int id,String firstName,String lastName,Date birthDate,String phone,String address,Gender gender,String cin,String email,List<Subject> subjects,Date hireDate) {
		super(id,firstName,lastName,birthDate,phone,address,gender,cin,email);
		this.subjects = subjects;
		this.hireDate = hireDate;
	}
	
	public List<Subject> getSubjects() {
        return subjects;
    }
    public void setSubject(List<Subject> subjects) {
        this.subjects = subjects;
    }
    
    public Date getHireDate() {
        return hireDate;
    }
    public void setHireDate(Date hireDate) {
        this.hireDate = hireDate;
    }
    
    @Override
    public String toString() {
        return """
                ┌───────────────────────────┐
                │ 🎓 Teacher BADGE           │
                ├───────────────────────────┤
                │ 🆔 ID        : %d
                │ 👤 Name      : %s %s
                │ 📧 Email     : %s
                │ 🏫 subjects     : %s
                └───────────────────────────┘
                """.formatted(
                        getId(),
                        getFirstName(),
                        getLastName(),
                        getEmail(),
                        getSubjects()
                    );
        }
}
