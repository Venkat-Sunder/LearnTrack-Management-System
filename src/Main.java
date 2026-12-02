import exception.InvalidInputException;
import exception.EntityNotFoundException;

import services.CourseService;
import services.EnrollmentService;
import services.StudentService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        System.out.println("Welcome to LearnTrack Admin Portal. Please go through the menu.");

        while (true) {

            System.out.println("\nMAIN MENU");
            System.out.println("1. Student Portal");
            System.out.println("2. Course Portal");
            System.out.println("3. Enrollment");
            System.out.println("4. Exit");

            try {

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // ================= STUDENT MENU =================
                    case 1:

                        boolean exitStudentMenu = false;

                        while (!exitStudentMenu) {

                            System.out.println("\nSTUDENT MENU");
                            System.out.println("1. Add Student");
                            System.out.println("2. View all Students");
                            System.out.println("3. View details of student");
                            System.out.println("4. Delete student");
                            System.out.println("5. Update student");
                            System.out.println("6. Exit student menu");

                            try {

                                int studMenu = sc.nextInt();
                                sc.nextLine();

                                switch (studMenu) {

                                    case 1: {
                                        System.out.println("To add a new student, enter Student Details.");

                                        System.out.println("First Name:");
                                        String firstName = sc.nextLine();

                                        System.out.println("Last Name:");
                                        String lastName = sc.nextLine();

                                        System.out.println("Student Email (Optional):");
                                        String email = sc.nextLine();

                                        System.out.println("Student Batch:");
                                        String batch = sc.next();//Line();

                                        System.out.println("Active (TRUE/FALSE):");
                                        Boolean active = sc.nextBoolean();
                                        //sc.nextLine();

                                        studentService.addStudent(firstName, lastName, email, batch, active);

                                        break;
                                    }

                                    case 2:
                                        //System.out.println("To view all students");
                                        studentService.getStudents();
                                        break;

                                    case 3: {
                                        System.out.println("To view student details");
                                        System.out.println("Student ID:");

                                        int studentID = sc.nextInt();
                                        sc.nextLine();

                                        studentService.getStudent(studentID);
                                        break;
                                    }

                                    case 4: {
                                        System.out.println("To delete a student, enter student ID:");

                                        int studId = sc.nextInt();
                                        sc.nextLine();

                                        studentService.removeStudent(studId);
                                        break;
                                    }

                                    case 5: {
                                        System.out.println("To update a student, enter student details");

                                        System.out.println("Student ID(MANDATORY):");
                                        int studentId = sc.nextInt();
                                        sc.nextLine();

                                        System.out.println("Student Email:");
                                        String email = sc.nextLine();

                                        System.out.println("Student First Name:");
                                        String firstName = sc.nextLine();

                                        System.out.println("Student Last Name:");
                                        String lastName = sc.nextLine();

                                        System.out.println("Student Active (TRUE/FALSE):");
                                        String activeStr = sc.nextLine();
                                        Boolean active;

                                        if(activeStr.isEmpty())
                                            active = null;

                                        else
                                            active = Boolean.parseBoolean(activeStr);
                                        //sc.nextLine();

                                        studentService.updateStudent(studentId, email, firstName, lastName, active);

                                        break;
                                    }

                                    case 6:
                                        System.out.println("Exiting Student Menu...");
                                        exitStudentMenu = true;
                                        break;

                                    default:
                                        System.out.println("Wrong Menu Option");
                                }

                            }
                            catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter appropriate value.");
                                sc.nextLine();
                            }
                            catch (InvalidInputException e) {
                                System.out.println("Invalid input: " + e.getMessage());
                            }
                            catch (EntityNotFoundException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }

                        break;


                    // ================= COURSE MENU =================
                    case 2:

                        boolean exitCourseMenu = false;

                        while (!exitCourseMenu) {

                            System.out.println("\nCOURSE MENU");
                            System.out.println("1. Add new course");
                            System.out.println("2. View all Courses");
                            System.out.println("3. View details of a course");
                            System.out.println("4. Delete course");
                            System.out.println("5. Update course");
                            System.out.println("6. Exit course menu");

                            try {

                                int courseMenu = sc.nextInt();
                                sc.nextLine();

                                switch (courseMenu) {

                                    case 1: {
                                        System.out.println("To add a course, enter Course Details.");

                                        System.out.println("Course Name:");
                                        String courseName = sc.nextLine();

                                        System.out.println("Course Description:");
                                        String courseDescription = sc.nextLine();

                                        System.out.println("Course Duration (in weeks):");
                                        int courseDuration = sc.nextInt();
                                        sc.nextLine();

                                        System.out.println("Course Active (TRUE/FALSE):");
                                        Boolean courseActive = sc.nextBoolean();
                                        sc.nextLine();

                                        courseService.addCourse(
                                                courseName, courseDescription,
                                                courseDuration, courseActive
                                        );

                                        break;
                                    }

                                    case 2:
                                        System.out.println("To view all course details");
                                        courseService.getCourses();
                                        break;

                                    case 3: {
                                        System.out.println("To view course details");
                                        System.out.println("Course ID:");

                                        int courseID = sc.nextInt();
                                        sc.nextLine();

                                        courseService.viewCourse(courseID);
                                        break;
                                    }

                                    case 4: {
                                        System.out.println("To deactivate course");
                                        System.out.println("Course ID:");

                                        int courseID = sc.nextInt();
                                        sc.nextLine();

                                        courseService.removeCourse(courseID);
                                        break;
                                    }

                                    case 5: {
                                        System.out.println("To update a course, enter Course details.");

                                        System.out.println("Course ID (Mandatory):");
                                        int courseID = sc.nextInt();
                                        sc.nextLine();

                                        System.out.println("Course Name:");
                                        String courseName = sc.nextLine();

                                        System.out.println("Course Description:");
                                        String courseDescription = sc.nextLine();

                                        System.out.println("Course Duration(Enter 0 if no change):");
                                        int courseDuration = sc.nextInt();
                                        sc.nextLine();

                                        System.out.println("Course Active (TRUE/FALSE):");
                                        String active = sc.nextLine();
                                        Boolean courseActive;

                                        if(active.isEmpty()){
                                            courseActive = null;
                                        }

                                        else

                                        courseActive  = Boolean.parseBoolean(active);
                                        //sc.nextLine();

                                        courseService.updateCourse(courseID, courseName, courseDescription, courseDuration, courseActive);

                                        break;
                                    }

                                    case 6:
                                        System.out.println("Exiting Course Menu...");
                                        exitCourseMenu = true;
                                        break;

                                    default:
                                        System.out.println("Wrong Menu Option");
                                }

                            }
                            catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter appropriate value.");
                                sc.nextLine();
                            }
                            catch (InvalidInputException e) {
                                System.out.println("Invalid input: " + e.getMessage());
                            }
                            catch (EntityNotFoundException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }

                        break;


                    // ================= ENROLLMENT MENU =================
                    case 3:

                        boolean exitEnrollmentMenu = false;

                        while (!exitEnrollmentMenu) {

                            System.out.println("\nENROLLMENT MENU");
                            System.out.println("1. Enroll a student");
                            System.out.println("2. View enrollments of a student");
                            System.out.println("3. Set Enrollment status");
                            System.out.println("4. Exit enrollment menu");

                            try {

                                int enrollmentMenu = sc.nextInt();
                                sc.nextLine();

                                switch (enrollmentMenu) {

                                    case 1: {
                                        System.out.println("To enroll a student, enter below details");

                                        System.out.println("Student ID:");
                                        int studentId = sc.nextInt();

                                        System.out.println("Course ID:");
                                        int courseID = sc.nextInt();
                                        sc.nextLine();

                                        System.out.println("Enrollment Status:");
                                        String status = sc.nextLine();

                                        System.out.println("Enrollment Date (DD/MM/YYYY):");
                                        String date = sc.nextLine();

                                        enrollmentService.enrollStudent(
                                                studentId, courseID, date, status
                                        );

                                        break;
                                    }

                                    case 2: {
                                        System.out.println("To view enrollment details of a student");
                                        System.out.println("Student ID:");

                                        int studentID = sc.nextInt();
                                        sc.nextLine();

                                        enrollmentService.viewEnrollment(studentID);
                                        break;
                                    }

                                    case 3: {
                                        System.out.println("To set enrollment status of a student");

                                        System.out.println("Student ID:");
                                        int studentID = sc.nextInt();
                                        sc.nextLine();

                                        System.out.println("Enter the status (COMPLETED/CANCELLED):");
                                        String status = sc.nextLine();

                                        enrollmentService.setEnrollmentStatus(studentID, status);
                                        break;
                                    }

                                    case 4:
                                        System.out.println("Exiting Enrollment Menu...");
                                        exitEnrollmentMenu = true;
                                        break;

                                    default:
                                        System.out.println("Wrong Menu Option");
                                }

                            }
                            catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter the correct data type.");
                                sc.nextLine();
                            }
                            catch (InvalidInputException e) {
                                System.out.println("Invalid input: " + e.getMessage());
                            }
                            catch (EntityNotFoundException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }

                        break;


                    // ================= EXIT MAIN MENU =================
                    case 4:
                        System.out.println("Thank You for using LearnTrack!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Wrong Menu Option");
                }

            }
            catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter appropriate value.");
                sc.nextLine();
            }
            catch (InvalidInputException e) {
                System.out.println("Invalid input: " + e.getMessage());
            }
            catch (EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

/*import exception.InvalidInputException;
import services.CourseService;
import services.EnrollmentService;
import services.StudentService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        System.out.println("Welcome to LearnTrack Admin Portal. Please go through the menu.");

        while (true) {

            System.out.println("\nMAIN MENU");
            System.out.println("1. Student Portal");
            System.out.println("2. Course Portal");
            System.out.println("3. Enrollment");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    // ================= STUDENT MENU =================
                    case 1:

                        boolean exitStudentMenu = false;

                        while (!exitStudentMenu) {

                            System.out.println("\nSTUDENT MENU");
                            System.out.println("1. Add Student");
                            System.out.println("2. View all Students");
                            System.out.println("3. View details of student");
                            System.out.println("4. Delete student");
                            System.out.println("5. Update student");
                            System.out.println("6. Exit student menu");

                            int studMenu = sc.nextInt();
                            sc.nextLine();

                            switch (studMenu) {

                                case 1:
                                    System.out.println("To add a new student, enter Student Details.");

                                    System.out.println("First Name:");
                                    String firstName = sc.nextLine();

                                    System.out.println("Last Name:");
                                    String lastName = sc.nextLine();

                                    System.out.println("Student Email (Optional):");
                                    String email = sc.nextLine();

                                    System.out.println("Student Batch:");
                                    String batch = sc.nextLine();

                                    System.out.println("Active:");
                                    Boolean active = sc.nextBoolean();
                                    sc.nextLine();

                                    studentService.addStudent(firstName, lastName, email, batch, active);
                                    break;

                                case 2:
                                    System.out.println("To view all students");
                                    studentService.getStudents();
                                    break;

                                case 3:
                                    System.out.println("To view student details");
                                    System.out.println("Student ID:");
                                    int studentID = sc.nextInt();
                                    sc.nextLine();

                                    studentService.getStudent(studentID);
                                    break;

                                case 4:
                                    System.out.println("To delete a student, enter student ID:");
                                    int studId = sc.nextInt();
                                    sc.nextLine();

                                    studentService.removeStudent(studId);
                                    break;

                                case 5:
                                    System.out.println("To update a student, enter student details");

                                    System.out.println("Student ID:");
                                    int studentId = sc.nextInt();
                                    sc.nextLine();

                                    System.out.println("Student Email:");
                                    email = sc.nextLine();

                                    System.out.println("Student First Name:");
                                    firstName = sc.nextLine();

                                    System.out.println("Student Last Name:");
                                    lastName = sc.nextLine();

                                    System.out.println("Student Active (TRUE/FALSE):");
                                    active = sc.nextBoolean();
                                    sc.nextLine();

                                    studentService.updateStudent(
                                            studentId, email, firstName, lastName, active
                                    );
                                    break;

                                case 6:
                                    System.out.println("Exiting Student Menu...");
                                    exitStudentMenu = true;
                                    break;

                                default:
                                    System.out.println("Wrong Menu Option");
                            }
                        }

                        break;


                    // ================= COURSE MENU =================
                    case 2:

                        boolean exitCourseMenu = false;

                        while (!exitCourseMenu) {

                            System.out.println("\nCOURSE MENU");
                            System.out.println("1. Add new course");
                            System.out.println("2. View all Courses");
                            System.out.println("3. View details of a course");
                            System.out.println("4. Delete course");
                            System.out.println("5. Update course");
                            System.out.println("6. Exit course menu");

                            int courseMenu = sc.nextInt();
                            sc.nextLine();

                            switch (courseMenu) {

                                case 1:
                                    System.out.println("To add a course, enter Course Details.");

                                    System.out.println("Course Name:");
                                    String courseName = sc.nextLine();

                                    System.out.println("Course Description:");
                                    String courseDescription = sc.nextLine();

                                    System.out.println("Course Duration (in weeks):");
                                    int courseDuration = sc.nextInt();
                                    sc.nextLine();

                                    System.out.println("Course Active:");
                                    Boolean courseActive = sc.nextBoolean();
                                    sc.nextLine();

                                    courseService.addCourse(
                                            courseName, courseDescription,
                                            courseDuration, courseActive
                                    );
                                    break;

                                case 2:
                                    System.out.println("To view all course details");
                                    courseService.getCourses();
                                    break;

                                case 3:
                                    System.out.println("To view course details");
                                    System.out.println("Course ID:");
                                    int courseID = sc.nextInt();
                                    sc.nextLine();

                                    courseService.viewCourse(courseID);
                                    break;

                                case 4:
                                    System.out.println("To deactivate course");
                                    System.out.println("Course ID:");
                                    courseID = sc.nextInt();
                                    sc.nextLine();

                                    courseService.removeCourse(courseID);
                                    break;

                                case 5:
                                    System.out.println("To update a course, enter Course details.");

                                    System.out.println("Course ID (Mandatory):");
                                    courseID = sc.nextInt();
                                    sc.nextLine();

                                    System.out.println("Course Name:");
                                    courseName = sc.nextLine();

                                    System.out.println("Course Description:");
                                    courseDescription = sc.nextLine();

                                    System.out.println("Course Duration:");
                                    courseDuration = sc.nextInt();
                                    sc.nextLine();

                                    System.out.println("Course Active (TRUE/FALSE):");
                                    courseActive = sc.nextBoolean();
                                    sc.nextLine();

                                    courseService.updateCourse(
                                            courseID, courseName, courseDescription,
                                            courseDuration, courseActive
                                    );
                                    break;

                                case 6:
                                    System.out.println("Exiting Course Menu...");
                                    exitCourseMenu = true;
                                    break;

                                default:
                                    System.out.println("Wrong Menu Option");
                            }
                        }

                        break;


                    // ================= ENROLLMENT MENU =================
                    case 3:

                        boolean exitEnrollmentMenu = false;

                        while (!exitEnrollmentMenu) {

                            System.out.println("\nENROLLMENT MENU");
                            System.out.println("1. Enroll a student");
                            System.out.println("2. View enrollments of a student");
                            System.out.println("3. Set Enrollment status");
                            System.out.println("4. Exit enrollment menu");

                            int enrollmentMenu = sc.nextInt();
                            sc.nextLine();

                            switch (enrollmentMenu) {

                                case 1:
                                    System.out.println("To enroll a student, enter below details");

                                    System.out.println("Student ID:");
                                    int studentId = sc.nextInt();

                                    System.out.println("Course ID:");
                                    int courseID = sc.nextInt();
                                    sc.nextLine();

                                    System.out.println("Enrollment Status:");
                                    String status = sc.nextLine();

                                    System.out.println("Enrollment Date (DD/MM/YYYY):");
                                    String date = sc.nextLine();

                                    enrollmentService.enrollStudent(
                                            studentId, courseID, date, status
                                    );
                                    break;

                                case 2:
                                    System.out.println("To view enrollment details of a student");
                                    System.out.println("Student ID:");
                                    int studentID = sc.nextInt();
                                    sc.nextLine();

                                    enrollmentService.viewEnrollment(studentID);
                                    break;

                                case 3:
                                    System.out.println("To set enrollment status of a student");

                                    System.out.println("Student ID:");
                                    studentID = sc.nextInt();
                                    sc.nextLine();

                                    System.out.println("Enter the status (COMPLETED/CANCELLED):");
                                    status = sc.nextLine();

                                    enrollmentService.setEnrollmentStatus(studentID, status);
                                    break;

                                case 4:
                                    System.out.println("Exiting Enrollment Menu...");
                                    exitEnrollmentMenu = true;
                                    break;

                                default:
                                    System.out.println("Wrong Menu Option");
                            }
                        }

                        break;


                    // ================= EXIT MAIN MENU =================
                    case 4:
                        System.out.println("Thank You for using LearnTrack!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Wrong Menu Option");
                }

            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}*/

/*
import entity.Course;
import entity.Enrollment;
import entity.Student;
import exception.InvalidInputException;
import services.CourseService;
import services.EnrollmentService;
import services.StudentService;

import java.util.Arrays;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to LearnTrack Admin Portal. Please go through the menu.");

        try{
        while (true) {
            System.out.println("MAIN MENU\n1. Student Portal\n2.Course Portal\n3.Enrollment\n4.Exit main menu");
            int choice = sc.nextInt();

            StudentService studentService = new StudentService();
            CourseService courseService = new CourseService();
            EnrollmentService enrollmentService = new EnrollmentService();

            boolean studentMenu = true;

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Student Portal. Check the menu");

                        while (studentMenu) {
                            System.out.println("1. Add Student\n2.View all Students\n3. View details of student\n4.Delete student\n5.Update student\n6.Exit student menu");

                            int studMenu = sc.nextInt();
                            sc.nextLine();

                            switch (studMenu) {
                                case 1:
                                    System.out.println("To add a new student, enter Student Details.");
                                    System.out.println("First Name:");
                                    String firstName = sc.nextLine();

                                    System.out.println("Last Name:");
                                    String lastName = sc.nextLine();

                                */
/*System.out.println("Student ID:");
                                int studID = sc.nextInt();*//*


                                    System.out.println("Student Email(Optional):");
                                    String email = sc.nextLine();

                                    System.out.println("Student Batch:");
                                    String batch = sc.nextLine();

                                    System.out.println("Active:");
                                    Boolean active = sc.nextBoolean();

                                    //Student student = new Student(firstName, lastName, studID, email, batch, active);
                                    studentService.addStudent(firstName, lastName, email, batch, active);
                                    //studentService.addStudent(student);

                                case 2:
                                    System.out.println("To view all students");
                                    studentService.getStudents();
                                    break;

                                case 3:
                                    System.out.println("To view student details");
                                    System.out.println("Student ID:");
                                    int studentID = sc.nextInt();

                                    studentService.getStudent(studentID);

                                case 4:
                                    System.out.println("To delete a student, enter student ID");
                                    int studId = sc.nextInt();
                                    studentService.removeStudent(studId);

                                case 5:
                                    System.out.println("To update a student, enter student details");
                                    System.out.println("Student ID:");
                                    int studentId = sc.nextInt();

                                    System.out.println("Student Email:");
                                    email = sc.nextLine();

                                    System.out.println("Student First Name:");
                                    firstName = sc.nextLine();

                                    System.out.println("Student Last Name:");
                                    lastName = sc.nextLine();

                                    System.out.println("To update, enter 'TRUE' or 'FALSE', press enter to skip\nStudent Active:");
                                    active = sc.nextBoolean();

                                    studentService.updateStudent(studentId, email, firstName, lastName, active);

                                case 6:
                                    System.out.println("Exiting Student Menu");
                                    studentMenu = false;
                                    break;

                                default:
                                    System.out.println("Wrong Menu Option");
                            }
                        }

                    case 2:
                        System.out.println("To view course details");
                        System.out.println("1. Add new course\n2.View all Courses\n3. View details of a course\n4.Delete course\n5.Update course\n6.Exit course menu");
                        choice = sc.nextInt();


                        switch (choice) {
                            case 1:
                                System.out.println("To add a course, enter Course Details.");

                                System.out.println("Course Name:");
                                String courseName = sc.next();

                                System.out.println("Course Description:");
                                String courseDescription = sc.nextLine();

                                System.out.println("Course Duration(in no.of weeks):");
                                int courseDuration = sc.nextInt();

                                System.out.println("Course Active:");
                                Boolean courseActive = sc.nextBoolean();

                                Course  =  new Course(courseID, courseName, courseDescription, courseDuration, courseActive);

                                courseService.addCourse(courseName, courseDescription, courseDuration, courseActive);

                            case 2:
                                System.out.println("To view all course details");
                                courseService.getCourses();

                            case 3:
                                System.out.println("To view course details");
                                System.out.println("Course ID:");
                                int courseID = sc.nextInt();

                                courseService.viewCourse(courseID);

                            case 4:
                                System.out.println("To deactivate course");
                                System.out.println("Course ID:");
                                courseID = sc.nextInt();

                                courseService.removeCourse(courseID);

                            case 5:
                                System.out.println("To update a course, enter Course details. Enter only to the required fields or else ");
                                System.out.println("Course ID(Mandatory):");
                                courseID = sc.nextInt();

                                System.out.println("Course Name:");
                                courseName = sc.nextLine();

                                System.out.println("Course Description:");
                                courseDescription = sc.nextLine();

                                System.out.println("Course Duration:");
                                courseDuration = sc.nextInt();

                                System.out.println("To update, enter 'TRUE' or 'FALSE', press enter to skip\nCourse Active:");
                                courseActive = sc.nextBoolean();

                                courseService.updateCourse(courseID, courseName, courseDescription, courseDuration, courseActive);

                            case 6:
                                System.out.println("Exiting Course Menu");
                                break;

                            default:
                                System.out.println("Wrong Menu Option");
                        }

                    case 3:
                        System.out.println("To view enrollment details");
                        System.out.println("1. Enroll a student\n2.View enrollments of a student\n3. Set Enrollment status\n4.Exit student menu");
                        choice = sc.nextInt();


                        switch (choice) {
                            case 1:
                                System.out.println("To enroll a student, enter below details");

                            */
/*System.out.println("Enrollment ID:");
                            int enrollmentID = sc.nextInt();*//*


                                System.out.println("Student ID");
                                int studentId = sc.nextInt();

                                System.out.println("Course ID:");
                                int courseID = sc.nextInt();

                                System.out.println("Enrollment Status:");
                                String status = sc.next();

                                System.out.println("Enrollment Date (Enter the date in DD/MM/YYYY):");
                                String date = sc.next();

                                //Enrollment enrollment = new Enrollment(enrollmentID, studentId, courseID, date, status);

                                enrollmentService.enrollStudent(studentId, courseID, date, status);

                            case 2:
                                System.out.println("To view enrollment details of a student");
                                System.out.println("Student ID:");
                                int studentID = sc.nextInt();

                                enrollmentService.viewEnrollment(studentID);

                            case 3:
                                System.out.println("To set enrollment status of a student");

                                System.out.println("Student ID:");
                                studentID = sc.nextInt();

                                System.out.println("Enter the status (COMPLETED/CANCELLED):");
                                status = sc.next();

                                enrollmentService.setEnrollmentStatus(studentID, status);

                            case 4:
                                System.out.println("Exiting Enrollment Menu");
                                break;

                            default:
                                System.out.println("Wrong Menu Option");
                        }

                    default:
                        System.out.println("Exiting Main Menu");
                }
            }

            catch(InvalidInputException ex)
            {
                System.out.println(ex.getMessage());
            }
        }
    }

    catch(InvalidInputException ex)
        {
            System.out.println(ex.getMessage());
        }
    }
}*/
