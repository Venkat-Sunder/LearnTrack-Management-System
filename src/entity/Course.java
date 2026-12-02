package entity;

public class Course {
    public int id;
    public String courseName;
    public String description;
    public int duration;
    public boolean active;

    static int courseCount = 0;

    public Course(int id, String courseName, String description, int duration, boolean active) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.duration = duration;
        this.active = active;
        courseCount++;
    }

    //getters
    public int getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDescription() {
        return description;
    }

    public int getDuration() {
        return duration;
    }

    //setters
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void displayCourse()
    {
        System.out.println("--------------------------------\n");
        System.out.println("Course ID: " + id);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Description: " + description);
        System.out.println("Course Duration: " + duration);
        System.out.println("Course Active: " + active);
        System.out.println("--------------------------------\n");
    }
}
