package model;

public class Student {
    private int roll_no;
    private String name;
    private String email;
    private String college;
    private int team_id;

    // Default constructor
    public Student() {}

    // Parameterized constructor
    public Student(int roll_no, String name, String email, String college, int team_id) {
        this.roll_no = roll_no;
        this.name = name;
        this.email = email;
        this.college = college;
        this.team_id = team_id;
    }

    // Getters and Setters
    public int getRoll_no() {
        return roll_no;
    }

    public void setRoll_no(int roll_no) {
        this.roll_no = roll_no;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public int getTeam_id() {
        return team_id;
    }

    public void setTeam_id(int team_id) {
        this.team_id = team_id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "roll_no=" + roll_no +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", college='" + college + '\'' +
                ", team_id=" + team_id +
                '}';
    }
}
