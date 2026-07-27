package controller;
import DAO.coordinatorDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Coordinator;
public class CoordinatorController {
    @FXML private TableView<Coordinator> table;
    @FXML private TableColumn<Coordinator,Integer> colId;
    @FXML private TableColumn<Coordinator,String> colContact;
    @FXML public void initialize(){
        colId.setCellValueFactory(new PropertyValueFactory<>("coordinator_id"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("phone"));
        table.setItems(FXCollections.observableArrayList(coordinatorDAO.getAll()));
    }
}
