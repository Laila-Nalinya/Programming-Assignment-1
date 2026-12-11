//Charunee Chailert (Diana)
//692115008
//692115008@cmu.ac.th

public class Student {
    private int studentID;
    private String firstName;
    private String lastName;

    public Student(int id, String fname, String lname) {
        this.studentID = id;
        this.firstName = fname;
        this.lastName = lname;
    }

    public int getID() {
        return this.studentID;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }
}