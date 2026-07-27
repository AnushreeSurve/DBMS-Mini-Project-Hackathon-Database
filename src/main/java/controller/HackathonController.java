package controller;

import DAO.HackathonDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Hackathon;

public class HackathonController {
    @FXML private TableView<Hackathon> table;
    @FXML private TableColumn<Hackathon, Integer> colId;
    @FXML private TableColumn<Hackathon, String> colName;
    @FXML private TableColumn<Hackathon, String> colDate;
    @FXML private TableColumn<Hackathon, String> colVenue;
    @FXML private TableColumn<Hackathon, String> colTheme;
    @FXML private TableColumn<Hackathon, String> colSponsor;
    @FXML private TableColumn<Hackathon, Integer> colCoordinator;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("hackathon_id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colVenue.setCellValueFactory(new PropertyValueFactory<>("venue"));
        colTheme.setCellValueFactory(new PropertyValueFactory<>("theme"));
        colSponsor.setCellValueFactory(new PropertyValueFactory<>("sponsor_name"));
        colCoordinator.setCellValueFactory(new PropertyValueFactory<>("coordinator_id"));
        ObservableList<Hackathon> data = FXCollections.observableArrayList(HackathonDAO.getAll());
        table.setItems(data);
    }
}