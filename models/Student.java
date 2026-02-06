package models;

import java.util.Date;

import enums.Gender;

public class Student extends Person{
	private Level level;
	private Date enrollmentDate;
	private String studentCode;
	
	public Student() {
		
	}
	public Student(int id,String firstName,String lastName,Date birthDate,String phone,String address,Gender gender,String cin,String email,Level level,Date enrollmentDate,String studentCode) {
		super(id,firstName,lastName,birthDate,phone,address,gender,cin,email);
		this.level = level;
		this.enrollmentDate = enrollmentDate;
		this.studentCode = studentCode;
	}
	
	public Level getLevel() {
        return level;
    }
    public void setCin(Level level) {
        this.level = level;
    }
    
    public Date getEnrollmentDate() {
        return enrollmentDate;
    }
    public void setCin(Date enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }
    
    public String getStudentCode() {
        return studentCode;
    }
    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }
    
    @Override
    public String toString() {
        return """
                ┌───────────────────────────┐
                │ 🎓 STUDENT BADGE           │
                ├───────────────────────────┤
                │ 🆔 ID        : %d
                │ 👤 Name      : %s %s
                │ 📧 Email     : %s
                │ 🏫 Level     : %s
                │ 🪪 Code      : %s
                └───────────────────────────┘
                """.formatted(
                        getId(),
                        getFirstName(),
                        getLastName(),
                        getEmail(),
                        getLevel(),
                        getStudentCode()
                    );
    }
}
