package util;

public class IDGenerator {
    public static int studentIDcounter = 0;
    public static int courseIDcounter = 0;
    public static int enrollIDcounter = 0;

    public static int getNextCourseID(){
        studentIDcounter++;
        return studentIDcounter;
    }

    public static int getNextEnrollmentID(){
        courseIDcounter++;
        return courseIDcounter;
    }

    public static int getNextStudentID(){
        enrollIDcounter++;
        return enrollIDcounter;
    }
}
