package controller;

import DAO.MentorDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Mentor;

public class MentorController {
    @FXML private TableView<Mentor> table;
    @FXML private TableColumn<Mentor,Integer> colId;
    @FXML private TableColumn<Mentor,String> colName;
    @FXML private TableColumn<Mentor,String> colExpertise;
    @FXML private TableColumn<Mentor,String> colEmail;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("Mentor_id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("Name"));
        colExpertise.setCellValueFactory(new PropertyValueFactory<>("Expertise"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("Email"));
        table.setItems(FXCollections.observableArrayList(MentorDAO.getAll()));
    }
}
