package model;

public class Mentor {
    private int mentor_id;
    private String name;
    private String expertise;
    private String email;

    // Constructor
    public Mentor(int mentor_id, String name, String expertise, String email) {
        this.mentor_id = mentor_id;
        this.name = name;
        this.expertise = expertise;
        this.email = email;
    }

    // Getters and Setters
    public int getMentor_id() {
        return mentor_id;
    }

    public void setMentor_id(int mentor_id) {
        this.mentor_id = mentor_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }
    
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return mentor_id + " | " + name + " | " + expertise;
    }
}
