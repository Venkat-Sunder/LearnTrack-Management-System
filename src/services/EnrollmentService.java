package services;
//package com.airtribe.learntrack.entity;

//import com.airtribe.learntrack.entity.Enrollment;
/*import com.airtribe.learntrack.entity.Student;*/
import entity.Enrollment;
import exception.EntityNotFoundException;
import util.IDGenerator;

import java.util.ArrayList;

public class EnrollmentService {
    ArrayList<Enrollment> enrollments = new ArrayList<Enrollment>();

    public void enrollStudent(int studentId, int courseId, String data, String status)
    {
        enrollments.add(new Enrollment(IDGenerator.getNextEnrollmentID(), studentId, courseId, data, status));
        System.out.println("Enrolled Successfully");
    }

    public void viewEnrollment(int studentId)
    {
        if(!enrollments.isEmpty()) {
            for (Enrollment enrollment : enrollments) {
                if (enrollment.getStudentId() == studentId) {
                    enrollment.displayEnrollment();
                    return;
                }
            }

            throw new EntityNotFoundException("Student ID not found in enrollments");
        }
        throw new EntityNotFoundException("Enrollments list empty");
    }

    public void setEnrollmentStatus(int studentID, String status)
    {
        for (Enrollment enrollment : enrollments)
        {
            if(enrollment.getStudentId() == studentID)
            {
                enrollment.setStatus(status);
                return;
            }
        }

        throw new EntityNotFoundException("Student ID not found in enrollments");
    }
}
