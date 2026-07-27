package controller;

import DAO.EvaluationDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Evaluation;

public class EvaluationController {
    @FXML private TableView<Evaluation> table;
    @FXML private TableColumn<Evaluation,Integer> colId;
    @FXML private TableColumn<Evaluation,Integer> colScore;
    @FXML private TableColumn<Evaluation,Integer> colSubmission;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("Eval_id"));
        colScore.setCellValueFactory(new PropertyValueFactory<>("Score"));
        colSubmission.setCellValueFactory(new PropertyValueFactory<>("Submission_id"));
        table.setItems(FXCollections.observableArrayList(EvaluationDAO.getAll()));
    }
}
