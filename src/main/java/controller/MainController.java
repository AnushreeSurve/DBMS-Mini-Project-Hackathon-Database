package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.animation.FadeTransition;
import javafx.scene.layout.StackPane;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.util.Duration;
import java.io.IOException;

public class MainController {

    @FXML
    private StackPane contentArea;

    @FXML
    private Label welcomeLabel;

    // Initialize (Fade-in animation for welcome text)
    @FXML
    public void initialize() {
        if (welcomeLabel != null) {
            FadeTransition fadeIn = new FadeTransition();
            fadeIn.setDuration(Duration.seconds(2));
            fadeIn.setNode(welcomeLabel);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        }
    }

    // Generic page loader method
    private void loadPage(String fxmlFile) {
        try {
            Node node = FXMLLoader.load(getClass().getResource("/fxml/" + fxmlFile));
            contentArea.getChildren().setAll(node);

            // Optional: Fade-in transition for loaded content
            FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.7), node);
            fadeIn.setFromValue(0);
            fadeIn.setToValue(1);
            fadeIn.play();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // -------------------------------
    // Sidebar Button Actions
    // -------------------------------
    @FXML
    private void openCoordinator() {
        System.out.println("Coordinator button clicked!");
        loadPage("coordinator.fxml");
    }

    @FXML
    private void openHackathon() {
        System.out.println("Hackathon button clicked!");
        loadPage("hackathon.fxml");
    }

    @FXML
    private void openTracks() {
        System.out.println("Track button clicked!");
        loadPage("track.fxml");
    }

    @FXML
    private void openTeams() {
        System.out.println("Team button clicked!");
        loadPage("team.fxml");
    }

    @FXML
    private void openStudents() {
        System.out.println("Student button clicked!");
        loadPage("student.fxml");
    }

    @FXML
    private void openSubmissions() {
        System.out.println("Submission button clicked!");
        loadPage("submission.fxml");
    }

    @FXML
    private void openMentors() {
        System.out.println("Mentor button clicked!");
        loadPage("mentor.fxml");
    }

    @FXML
    private void openEvaluation() {
        System.out.println("Evaluation button clicked!");
        loadPage("evaluation.fxml");
    }

    @FXML
    private void openSponsors() {
        System.out.println("Sponsor button clicked!");
        loadPage("sponsor.fxml");
    }

    @FXML
    private void openFunds() {
        System.out.println("Funds button clicked!");
        loadPage("funds.fxml");
    }

    @FXML
    private void openOffers() {
        System.out.println("Offers button clicked!");
        loadPage("offers.fxml");
    }

    @FXML
    private void openJudges() {
        System.out.println("Judge button clicked!");
        loadPage("judge.fxml");
    }
}
