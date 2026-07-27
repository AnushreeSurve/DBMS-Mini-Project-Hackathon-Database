package model;

public class Offers {
    private int hackathon_id;
    private int track_id;
    private double prize_money;
    private String problem_statement;

    public Offers(int hackathon_id, int track_id, double prize_money, String problem_statement) {
        this.hackathon_id = hackathon_id;
        this.track_id = track_id;
        this.prize_money = prize_money;
        this.problem_statement = problem_statement;
    }

    public int getHackathon_id() {
        return hackathon_id;
    }

    public void setHackathon_id(int hackathon_id) {
        this.hackathon_id = hackathon_id;
    }

    public int getTrack_id() {
        return track_id;
    }

    public void setTrack_id(int track_id) {
        this.track_id = track_id;
    }

    public Double getPrize_money() {
        return prize_money;
    }

    public void setPrize_money(Double prize_money) {
        this.prize_money = prize_money;
    }
    
    public String getProblem_statement() {
        return problem_statement;
    }

    public void setProblem_statement(String problem_statement) {
        this.problem_statement = problem_statement;
    }


    @Override
    public String toString() {
        return hackathon_id + " | Sponsor: " + track_id + " | " + prize_money;
    }
}
