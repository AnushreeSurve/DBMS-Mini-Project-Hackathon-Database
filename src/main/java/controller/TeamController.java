package controller;

import DAO.TeamDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Team;

public class TeamController {
    @FXML private TableView<Team> table;
    @FXML private TableColumn<Team,Integer> colId;
    @FXML private TableColumn<Team,String> colName;
    @FXML private TableColumn<Team,Integer> colLeader;
    @FXML private TableColumn<Team,Integer> colTrack;
    @FXML private TableColumn<Team,Integer> colHackathon;
    @FXML private TableColumn<Team,Integer> colMentor;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("Team_id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("Team_name"));
        colLeader.setCellValueFactory(new PropertyValueFactory<>("Leader_id"));
        colTrack.setCellValueFactory(new PropertyValueFactory<>("Track_id"));
        colHackathon.setCellValueFactory(new PropertyValueFactory<>("Hackathon_id"));
        colMentor.setCellValueFactory(new PropertyValueFactory<>("Mentor_id"));
        table.setItems(FXCollections.observableArrayList(TeamDAO.getAll()));
    }
}
