package model;

public class Track {
    private int track_id;
    private String track_name;
    private int hackathon_id;
    private String description;

    // Constructor
    public Track(int track_id, String track_name, int hackathon_id, String description) {
        this.track_id = track_id;
        this.track_name = track_name;
        this.hackathon_id = hackathon_id;
        this.description = description;
    }

    // Getters and Setters
    public int getTrack_id() {
        return track_id;
    }

    public void setTrack_id(int track_id) {
        this.track_id = track_id;
    }

    public String getTrack_name() {
        return track_name;
    }

    public void setTrack_name(String track_name) {
        this.track_name = track_name;
    }

    public int getHackathon_id() {
        return hackathon_id;
    }

    public void setHackathon_id(int hackathon_id) {
        this.hackathon_id = hackathon_id;
    }
    
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Optional for TableView readable text
    @Override
    public String toString() {
        return track_name + " (Hackathon ID: " + hackathon_id + ")";
    }
}
