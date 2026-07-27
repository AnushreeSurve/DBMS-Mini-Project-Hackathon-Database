package controller;

import DAO.JudgeDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Judge;

public class JudgeController {
    @FXML private TableView<Judge> table;
    @FXML private TableColumn<Judge,Integer> colId;
    @FXML private TableColumn<Judge,String> colEmail;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("Track_judge_id"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("Track_judge_email"));
        table.setItems(FXCollections.observableArrayList(JudgeDAO.getAll()));
    }
}
