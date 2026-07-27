package model;

public class Evaluation {
    private int eval_id;
    private int score;
	private int submission_id;

    public Evaluation(int eval_id, int submission_id, int score) {
        this.eval_id = eval_id;
        this.submission_id = submission_id;
        this.score = score;
    }

    public int getEval_id() {
        return eval_id;
    }

    public void setEval_id(int eval_id) {
        this.eval_id = eval_id;
    }

    public int getSubmission_id() {
        return submission_id;
    }

    public void setSubmission_id(int team_id) {
        this.submission_id = team_id;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }


    @Override
    public String toString() {
        return eval_id + " | Submission: " + submission_id + " | Score: " + score + " | ";
    }
}
