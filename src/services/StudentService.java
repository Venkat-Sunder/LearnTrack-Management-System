package services;

//import com.airtribentity.Student;
import entity.Student;
import exception.EntityNotFoundException;
import util.IDGenerator;

import java.util.ArrayList;

public class StudentService  {
    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String firstName, String lastName, String email, String batch, Boolean active){

        if(email.isEmpty())
            students.add(new Student(firstName, lastName, IDGenerator.getNextStudentID(), batch, active));

        else
            students.add(new Student(firstName, lastName, IDGenerator.getNextStudentID(), email, batch, active));

        System.out.println("Student added");
    }

    /*public void addStudent(Student student){
        students.add(student);
        System.out.println("Student added");
    }*/

    public void removeStudent(int ID){
        if(!IsListEmpty()) {
            for (Student student : students) {
                if (student.getId() == ID) {
                    student.setActive(false);
                    System.out.println("Student removed");
                    return;
                }
            }
            throw new EntityNotFoundException("Student with ID " + ID + " not found");
            //System.out.println("Student Not Found");
        }

        throw new EntityNotFoundException("Student list is empty");
    }

    public void getStudent(int id){
        if(!IsListEmpty()) {
            for (Student student : students) {
                if (student.getId() == id) {
                    student.displayInfo();

                /*System.out.println("Name: "+student.getDisplayName() + " ID: "+student.getId() + " Email: "+student.getEmail()+
                        " Batch: "+student.getBatch() + " Active: "+student.getActive());*/

                    return;
                }
            }
            throw new EntityNotFoundException("Student with ID " + id + " not found");
            //System.out.println("Student Not Found");
        }

        throw new EntityNotFoundException("Student list is empty");
    }

    public void getStudents()
    {
        if(!IsListEmpty()) {
            for (Student student : students) {
                student.displayInfo();
            }
            return;
        }

        throw new EntityNotFoundException("Students list is empty");
    }

    public void updateStudent(int Id, String email, String firstName, String lastName,  Boolean active)
    {
        for(Student student : students){
            if(student.getId() == Id){

                if(!email.isEmpty())
                    student.setEmail(email);

                if(!firstName.isEmpty())
                    student.setFirstName(firstName);

                if(!lastName.isEmpty())
                    student.setLastName(lastName);

                if(active!=null)
                    student.setActive(active);

                System.out.println("Student Updated");
                return;
            }
        }

        throw new EntityNotFoundException("Student with ID " + Id + " not found");
        //System.out.println("Student Not Found");
    }

    public boolean IsListEmpty()
    {
        if(students.isEmpty())
            return true;

        return false;
    }
}
