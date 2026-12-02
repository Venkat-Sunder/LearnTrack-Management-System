package entity;

public class Enrollment {
    public int id;
    public String status;
    public int studentId;
    public int courseId;
    public String enrollmentDate;

    public Enrollment(int id, int studentId, int courseId, String enrollmentDate,  String status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }
    //setters
    public void setStudentId(int studentId){
        this.studentId = studentId;
    }
    public void setCourseId(int courseId){
        this.courseId = courseId;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public void setEnrollmentDate(String enrollmentDate){
        this.enrollmentDate = enrollmentDate;
    }

    //getters
    public int getId(){ return this.id; }
    public String getEnrollmentDate(){
        return this.enrollmentDate;
    }
    public String getStatus(){
        return this.status;
    }
    public int getStudentId(){
        return this.studentId;
    }
    public int getCourseId(){
        return this.courseId;
    }

    public void displayEnrollment()
    {
        System.out.println("--------------------------------\n");
        System.out.println("Student ID: " + this.studentId);
        System.out.println("Course ID: " + this.courseId);
        System.out.println("Enrollment Date: " + this.enrollmentDate);
        System.out.println("Status: " + this.status);
        System.out.println("--------------------------------\n");
    }

}
