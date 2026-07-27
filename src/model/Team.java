package model;

public class Team {
    private int team_id;
    private String team_name;
    private int leader_id;
    private int track_id;
    private int hackathon_id;
    private int mentor_id;

    // Constructor
    public Team(int team_id, String team_name, int leader_id, int track_id, int hackathon_id, int mentor_id) {
        this.team_id = team_id;
        this.team_name = team_name;
        this.leader_id = leader_id;
        this.track_id = track_id;
        this.hackathon_id = hackathon_id;
        this.mentor_id = mentor_id;
    }

    // Getters and Setters
    public int getTeam_id() {
        return team_id;
    }

    public void setTeam_id(int team_id) {
        this.team_id = team_id;
    }

    public String getTeam_name() {
        return team_name;
    }

    public void setTeam_name(String team_name) {
        this.team_name = team_name;
    }

    public int getLeader_id() {
        return leader_id;
    }

    public void setLeader_id(int leader_id) {
        this.leader_id = leader_id;
    }
    
    public int getTrack_id() {
        return track_id;
    }

    public void setTrack_id(int track_id) {
        this.track_id = track_id;
    }
    
    public int getHackathon_id() {
        return hackathon_id;
    }

    public void setHackathon_id(int hackathon_id) {
        this.hackathon_id = hackathon_id;
    }
    
    public int getMentor_id() {
        return mentor_id;
    }

    public void setMentor_id(int mentor_id) {
        this.mentor_id = mentor_id;
    }

    @Override
    public String toString() {
        return team_id + " | " + team_name + " | Track ID: " + track_id;
    }
}
