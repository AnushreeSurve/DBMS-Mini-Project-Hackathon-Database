package controller;

import DAO.TrackDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.Track;

public class TrackController {

    @FXML private TableView<Track> trackTable;
    @FXML private TableColumn<Track, Integer> colId;
    @FXML private TableColumn<Track, String> colName;
    @FXML private TableColumn<Track, Integer> colHackathonId;
    @FXML private TableColumn<Track, String> colDescription;
    @FXML private TextField searchField;

    private final TrackDAO trackDAO = new TrackDAO();
    private ObservableList<Track> trackList;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("track_id"));
        colName.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("track_name"));
        colHackathonId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("hackathon_id"));
        colDescription.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("description"));

        loadTracks();
    }

    private void loadTracks() {
        trackList = FXCollections.observableArrayList(trackDAO.getAll());
        trackTable.setItems(trackList);
    }

    @FXML
    private void refreshTable() {
        loadTracks();
    }

    // 🔹 Add Track
    @FXML
    private void showAddTrackDialog() {
        Dialog<Track> dialog = new Dialog<>();
        dialog.setTitle("Add New Track");
        dialog.setHeaderText("Enter Track Details");

        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        TextField idField = new TextField();
        idField.setPromptText("Track ID");

        TextField nameField = new TextField();
        nameField.setPromptText("Track Name");

        TextField hackathonField = new TextField();
        hackathonField.setPromptText("Hackathon ID");
        
        TextField descField = new TextField();
        descField.setPromptText("Description");

        grid.add(new Label("Track ID:"), 0, 0);
        grid.add(idField, 1, 0);
        grid.add(new Label("Track Name:"), 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(new Label("Hackathon ID:"), 0, 2);
        grid.add(hackathonField, 1, 2);
        grid.add(new Label("Description:"), 0, 3);
        grid.add(descField, 1, 3);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                return new Track(
                        Integer.parseInt(idField.getText()),
                        nameField.getText(),
                        Integer.parseInt(hackathonField.getText()),
                        descField.getText()
                );
            }
            return null;
        });

        dialog.showAndWait().ifPresent(track -> {
            trackDAO.insert(track);
            loadTracks();
        });
    }

    // 🔹 Update Track
    @FXML
    private void updateTrack() {
        Track selected = trackTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Select a track to update!");
            return;
        }

        Dialog<Track> dialog = new Dialog<>();
        dialog.setTitle("Update Track");
        dialog.setHeaderText("Modify Track Details");

        ButtonType updateButtonType = new ButtonType("Update", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(updateButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        Label idLabel = new Label(Integer.toString(selected.getTrack_id()));
        TextField nameField = new TextField(selected.getTrack_name());
        TextField hackathonField = new TextField(Integer.toString(selected.getHackathon_id()));
        TextField descField = new TextField(selected.getDescription());

        grid.add(new Label("Track ID:"), 0, 0);
        grid.add(idLabel, 1, 0);
        grid.add(new Label("Track Name:"), 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(new Label("Hackathon ID:"), 0, 2);
        grid.add(hackathonField, 1, 2);
        grid.add(new Label("Description:"), 0, 3);
        grid.add(descField, 1, 3);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == updateButtonType) {
                selected.setTrack_name(nameField.getText().trim());
                selected.setDescription(descField.getText().trim());
                
                String hkText = hackathonField.getText().trim();
                if (!hkText.isEmpty()) {
                    selected.setHackathon_id(Integer.parseInt(hkText));
                }
                return selected;
            }
            return null;
        });

        java.util.Optional<Track> result = dialog.showAndWait();
        if (result.isPresent()) {
            trackDAO.update(result.get());
            loadTracks();
        }
    }

    // 🔹 Delete Track
    @FXML
    private void deleteTrack() {
        Track selected = trackTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            trackDAO.delete(selected.getTrack_id());
            loadTracks();
        } else {
            showAlert("Select a track to delete!");
        }
    }

    // 🔹 Search Track
    @FXML
    private void searchTrack() {
        String keyword = searchField.getText();
        if (keyword.isEmpty()) {
            loadTracks();
        } else {
            trackList = FXCollections.observableArrayList(trackDAO.searchByName(keyword));
            trackTable.setItems(trackList);
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
