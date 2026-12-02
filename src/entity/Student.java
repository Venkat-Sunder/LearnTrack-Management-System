package entity;

public class Student extends Person {
    private String batch;
    private boolean active;


    public Student(String firstName, String lastName, int Id, String email,String batch, boolean active)
    {
        super(firstName, lastName, Id, email);
        this.batch = batch;
        this.active = active;
    }

    public Student(String firstName, String lastName, int Id, String batch, boolean active)
    {
        super(firstName, lastName, Id);
        this.batch = batch;
        this.active = active;
    }

    //getters
    public int getId()
        {
        return this.id;
    }

    public String getFirstName()
    {
        return this.firstName;
    }

    public String getLastName()
    {
        return this.lastName;
    }

    public String getBatch()
    {
        return this.batch;
    }

    public String getEmail()
    {
        return this.email;
    }

    public boolean getActive()
    {
        return this.active;
    }

    @Override
    public void displayInfo()
    {
        System.out.println("--------------------------------\n");
        System.out.println("ID: "+this.id);
        System.out.println("First Name: " + this.firstName);
        System.out.println("Last Name: " + this.lastName);
        System.out.println("Batch: " + this.batch);
        System.out.println("Active: " + this.active);
        System.out.println("Email: " + this.email);
        System.out.println("--------------------------------\n");
    }

    //setters
    public void setActive(boolean active)
    {
        this.active = active;
    }

    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }
}
