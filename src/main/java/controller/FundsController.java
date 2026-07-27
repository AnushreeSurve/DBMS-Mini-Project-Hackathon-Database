package controller;

import DAO.FundsDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Funds;

public class FundsController {
	@FXML private TableView<Funds> table;
    @FXML private TableColumn<Funds,Integer> colHackathonId;
    @FXML private TableColumn<Funds,String> colSponsorshipTier;
    @FXML private TableColumn<Funds,Integer> colSponsorId;
    @FXML private TableColumn<Funds,Integer> colFundAmount;

    public void initialize() {
    	colHackathonId.setCellValueFactory(new PropertyValueFactory<>("Hackathon_id"));
    	colSponsorshipTier.setCellValueFactory(new PropertyValueFactory<>("Sponsorship_tier"));
    	colSponsorId.setCellValueFactory(new PropertyValueFactory<>("Sponsor_id"));
    	colFundAmount.setCellValueFactory(new PropertyValueFactory<>("Fund_amount"));
        table.setItems(FXCollections.observableArrayList(FundsDAO.getAll()));
    }
}
