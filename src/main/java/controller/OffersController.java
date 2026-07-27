package controller;

import DAO.OffersDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Offers;

public class OffersController {
    @FXML private TableView<Offers> table;
    @FXML private TableColumn<Offers,Integer> colId;
    @FXML private TableColumn<Offers,String> colTrackId;
    @FXML private TableColumn<Offers,String> colPS;
    @FXML private TableColumn<Offers,Double> colPrize;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("Hackathon_id"));
        colTrackId.setCellValueFactory(new PropertyValueFactory<>("Track_id"));
        colPS.setCellValueFactory(new PropertyValueFactory<>("Problem_statement"));
        colPrize.setCellValueFactory(new PropertyValueFactory<>("Prize_money"));
        table.setItems(FXCollections.observableArrayList(OffersDAO.getAll()));
    }
}
