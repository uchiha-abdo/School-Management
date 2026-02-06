package models;

import java.util.Date;
import java.util.List;

import enums.Gender;

public class Staff extends Person{
	private Date hireDate;
    private List<Role> roles;
    
    public Staff() {
		
	}
	public Staff(int id,String firstName,String lastName,Date birthDate,String phone,String address,Gender gender,String cin,String email,Date hireDate,List<Role> roles) {
		super(id,firstName,lastName,birthDate,phone,address,gender,cin,email);
		this.hireDate = hireDate;
		this.roles = roles;
	}
	
    public Date getHireDate() {
        return hireDate;
    }
    public void setHireDate(Date hireDate) {
        this.hireDate = hireDate;
    }
    
    public List<Role> getRoles() {
        return roles;
    }
    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }
    
    @Override
    public String toString() {
        return """
                ┌───────────────────────────┐
                │ 🎓 Staff BADGE           │
                ├───────────────────────────┤
                │ 🆔 ID        : %d
                │ 👤 Name      : %s %s
                │ 📧 Email     : %s
                │ 🏫 role      : %s
                └───────────────────────────┘
                """.formatted(
                        getId(),
                        getFirstName(),
                        getLastName(),
                        getEmail(),
                        getRoles()
                    );
        }
}
