package entity;

public class Person {
    public String firstName;
    public String lastName;
    public int id;
    public String email;
    public boolean active;

    public Person(String firstName, String lastName, int id, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.email = email;
    }

    public Person(String firstName, String lastName, int id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
    }

    public String getDisplayName() {
        return firstName + " " + lastName;
    }

    public void displayInfo()
    {
        System.out.println("ID: "+this.id);
        System.out.println("First Name: " + this.firstName);
        System.out.println("Last Name: " + this.lastName);
        System.out.println("Email: "+this.email);
    }
}

