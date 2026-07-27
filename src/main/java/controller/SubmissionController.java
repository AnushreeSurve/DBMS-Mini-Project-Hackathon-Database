package controller;

import DAO.SubmissionDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Submission;

public class SubmissionController {
    @FXML private TableView<Submission> table;
    @FXML private TableColumn<Submission,Integer> colId;
    @FXML private TableColumn<Submission,String> colTitle;
    @FXML private TableColumn<Submission,String> colLink;
    @FXML private TableColumn<Submission,String> colTime;
    @FXML private TableColumn<Submission,Integer> colTeam;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("Submission_id"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("Project_title"));
        colLink.setCellValueFactory(new PropertyValueFactory<>("Link"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("Submission_time"));
        colTeam.setCellValueFactory(new PropertyValueFactory<>("Team_id"));
        table.setItems(FXCollections.observableArrayList(SubmissionDAO.getAll()));
    }
}
