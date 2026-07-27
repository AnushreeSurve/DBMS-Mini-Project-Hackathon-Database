package model;

public class Funds {
    private String Sponsorship_tier;
    private double Fund_amount;
    private int Sponsor_id;
    private int Hackathon_id;

    public Funds(String sponsorship_tier, double amount, int sponsor, int hackathon) {
        this.Sponsorship_tier = sponsorship_tier;
        this.Fund_amount = amount;
        this.Sponsor_id = sponsor;
        this.Hackathon_id = hackathon;
    }

    public String getSponsorship_tier() { return Sponsorship_tier; }
    public double getFund_amount() { return Fund_amount; }
    public int getSponsor_id() { return Sponsor_id; }
    public int getHackathon_id() { return Hackathon_id; }
}
