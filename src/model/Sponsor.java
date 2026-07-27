package model;

public class Sponsor {
    private int sponsor_id;
    private String sponsor_name;
    private String contact_person;
    private String email;

    public Sponsor(int sponsor_id, String sponsor_name, String contact_person, String email) {
        this.sponsor_id = sponsor_id;
        this.sponsor_name = sponsor_name;
        this.contact_person = contact_person;
        this.email = email;
    }

    public int getSponsor_id() {
        return sponsor_id;
    }

    public void setSponsor_id(int sponsor_id) {
        this.sponsor_id = sponsor_id;
    }

    public String getSponsor_name() {
        return sponsor_name;
    }

    public void setSponsor_name(String sponsor_name) {
        this.sponsor_name = sponsor_name;
    }

    public String getContact_person() {
        return contact_person;
    }

    public void setContact_person(String contact_person) {
        this.contact_person = contact_person;
    }
    
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return sponsor_id + " | " + sponsor_name + " | " + contact_person + " | " + email;
    }
}
