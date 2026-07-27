package model;

import java.sql.Date;

public class Hackathon {

    private int hackathon_id;
    private String name;
    private String theme;
    private Date date;
    private String sponsor_name;
    private String venue;
    private int coordinator_id;

    // Default constructor
    public Hackathon() {}

    // Parameterized constructor
    public Hackathon(int hackathon_id, String name, String theme, Date date, String sponsor_name, String venue, int coordinator_id) {
        this.hackathon_id = hackathon_id;
        this.name = name;
        this.theme = theme;
        this.date = date;
        this.sponsor_name = sponsor_name;
        this.venue = venue;
        this.coordinator_id = coordinator_id;
    }

    // Getters and Setters
    public int getHackathon_id() {
        return hackathon_id;
    }

    public void setHackathon_id(int hackathon_id) {
        this.hackathon_id = hackathon_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getSponsor_name() {
        return sponsor_name;
    }

    public void setSponsor_name(String sponsor_name) {
        this.sponsor_name = sponsor_name;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public int getCoordinator_id() {
        return coordinator_id;
    }

    public void setCoordinator_id(int coordinator_id) {
        this.coordinator_id = coordinator_id;
    }

    @Override
    public String toString() {
        return "Hackathon{" +
                "hackathon_id=" + hackathon_id +
                ", name='" + name + '\'' +
                ", theme='" + theme + '\'' +
                ", date=" + date +
                ", sponsor_name=" + sponsor_name +
                ", venue='" + venue + '\'' +
                ", coordinator_id=" + coordinator_id +
                '}';
    }
}
