package models;

import java.time.LocalDateTime;
import java.util.Date;

public class Course {
	private int id;
    private ClassRoom classRoom;
    private Group group;
    private AcademicClass academicClass;
    private Date date;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Teacher teacher;
    private Subject subject;
    
    public Course() {
		
	}
    public Course(int id,ClassRoom classRoom,AcademicClass academicClass,Group group,Date date,LocalDateTime startDate,LocalDateTime endDate,Teacher teacher,Subject subject) {
		this.id = id;
		this.classRoom = classRoom;
		this.group = group;
		this.academicClass = academicClass;
		this.date = date;
		this.startDate = startDate;
		this.endDate = endDate;
		this.teacher = teacher;
		this.subject = subject;
	}
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    
    public ClassRoom getClassRoom() {
        return classRoom;
    }
    public void setClassRoom(ClassRoom classRoom) {
        this.classRoom = classRoom;
    }
    
    public Group getGroup() {
        return group;
    }
    public void setGroup(Group group) {
        this.group = group;
    }
    
    public AcademicClass getAcademicClass() {
        return academicClass;
    }
    public void setAcademicClass(AcademicClass academicClass) {
        this.academicClass = academicClass;
    }
    
    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }
    
    public LocalDateTime getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }
    
    public LocalDateTime getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }
    
    public Teacher getTeacher() {
        return teacher;
    }
    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }
    
    public Subject getSubject() {
        return subject;
    }
    public void setSubject(Subject subject) {
        this.subject = subject;
    }
    
    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", classRoom='" + classRoom + '\'' +
                ", group='" + group + '\'' +
                ", academicClass='" + academicClass + '\'' +
                ", date='" + date + '\'' +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", teacher='" + teacher + '\'' +
                ", subject='" + subject + '\'' +
                '}';
    }
}
