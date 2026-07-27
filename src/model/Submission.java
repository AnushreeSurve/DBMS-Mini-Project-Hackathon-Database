package model;

import java.sql.Timestamp;

public class Submission {
    private int submission_id;
    private int team_id;
    private String project_title;
    private String link;
    private Timestamp submission_time;

    public Submission(int submission_id, int team_id, String project_title, String link, Timestamp submission_time) {
        this.submission_id = submission_id;
        this.team_id = team_id;
        this.project_title = project_title;
        this.link = link;
        this.submission_time = submission_time;
    }

    public int getSubmission_id() {
        return submission_id;
    }

    public void setSubmission_id(int submission_id) {
        this.submission_id = submission_id;
    }

    public int getTeam_id() {
        return team_id;
    }

    public void setTeam_id(int team_id) {
        this.team_id = team_id;
    }

    public String getProject_title() {
        return project_title;
    }

    public void setProject_title(String project_title) {
        this.project_title = project_title;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }
    
    public Timestamp getSubmission_time() {
        return submission_time;
    }

    public void setSubmission_time(Timestamp submission_time) {
        this.submission_time = submission_time;
    }

    @Override
    public String toString() {
        return submission_id + " | " + project_title + " | " + link + " | Team ID: " + team_id;
    }
}
