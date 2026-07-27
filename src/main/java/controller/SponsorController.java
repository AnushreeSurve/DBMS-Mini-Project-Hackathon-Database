package controller;

import DAO.SponsorDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Sponsor;

public class SponsorController {
    @FXML private TableView<Sponsor> table;
    @FXML private TableColumn<Sponsor,Integer> colId;
    @FXML private TableColumn<Sponsor,String> colName;
    @FXML private TableColumn<Sponsor,String> colEmail;
    @FXML private TableColumn<Sponsor,String> colContact;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("Sponsor_id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("Sponsor_name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("Email"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("Contact_person"));
        table.setItems(FXCollections.observableArrayList(SponsorDAO.getAll()));
    }
}
