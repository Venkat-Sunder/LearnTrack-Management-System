package services;

import entity.Course;
//import com.airtribe.learntrack.entity.Course;
//import entity.Student;
import exception.EntityNotFoundException;
import util.IDGenerator;


import java.util.ArrayList;

public class CourseService {
    ArrayList<Course> courses =  new ArrayList<>();

    public void addCourse(String courseName, String desc, int duration, Boolean active){
        courses.add(new Course(IDGenerator.getNextCourseID(), courseName, desc, duration, active));
        System.out.println("Course added");
    }

    public void removeCourse(int id){
        for(Course c : courses){
            if(c.getId() == id){
                c.setActive(false);
                System.out.println("Course removed");
                return;
            }
        }
        throw new EntityNotFoundException("Course not found");
        //System.out.println("Course not found");
    }

    public void viewCourse(int id){
        for(Course c : courses){
            if(c.getId() == id){
                c.displayCourse();
                return;
            }
        }

        throw new EntityNotFoundException("Course not found");
        //System.out.println("Course not found");
    }

    public void getCourses(){
        if(!courses.isEmpty()) {
            for (Course c : courses) {
                c.displayCourse();
            }
            return;
        }

        throw new EntityNotFoundException("Courses list empty");
    }

    public void updateCourse(int id, String courseName, String desc, int duration, Boolean active){
        for(Course c : courses)
        {
            if(c.getId() == id)
            {
                if(!courseName.isEmpty())
                {
                    c.setCourseName(courseName);
                }

                if(!desc.isEmpty())
                {
                    c.setDescription(desc);
                }

                if(duration!=0)
                {
                    c.setDuration(duration);
                }

                if (active!=null) {
                    c.setActive(active);
                }

                System.out.println("Course updated");
                return;
            }
        }

        throw new EntityNotFoundException("Course not found");
    }
}