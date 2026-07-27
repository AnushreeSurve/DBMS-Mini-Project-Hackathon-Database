package model;

public class Judge {
    private int track_judge_id;
    private String track_judge_email;

    public Judge(int track_judge_id, String track_judge_email) {
        this.track_judge_id = track_judge_id;
        this.track_judge_email = track_judge_email;
    }

    public int getTrack_judge_id() {
        return track_judge_id;
    }

    public void setTrack_judge_id(int judge_id) {
        this.track_judge_id = judge_id;
    }

    public String getTrack_judge_email() {
        return track_judge_email;
    }

    public void setTrack_judge_email(String track_judge_email) {
        this.track_judge_email = track_judge_email;
    }

    @Override
    public String toString() {
        return track_judge_id + " | " + track_judge_email;
    }
}
