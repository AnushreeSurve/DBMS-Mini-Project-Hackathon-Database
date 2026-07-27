package controller;

import java.util.Optional;

import DAO.StudentDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.Student;

public class StudentController {

    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student, Integer> colRoll;
    @FXML private TableColumn<Student, String> colName;
    @FXML private TableColumn<Student, String> colEmail;
    @FXML private TableColumn<Student, String> colCollege;
    @FXML private TableColumn<Student, Integer> colTeam;
    @FXML private TextField searchField;

    private final StudentDAO studentDAO = new StudentDAO();
    private ObservableList<Student> studentList;

    @FXML
    public void initialize() {
        colRoll.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("roll_no"));
        colName.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));
        colCollege.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("college"));
        colTeam.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("team_id"));

        loadStudents();
    }

    private void loadStudents() {
        studentList = FXCollections.observableArrayList(studentDAO.getAll());
        studentTable.setItems(studentList);
    }

    @FXML
    private void refreshTable() {
        loadStudents();
    }

    // 🔹 POPUP FORM to ADD NEW STUDENT
    @FXML
    private void showAddStudentDialog() {
        Dialog<Student> dialog = new Dialog<>();
        dialog.setTitle("Add New Student");
        dialog.setHeaderText("Enter Student Details");

        // Add buttons
        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

        // Create form layout
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        TextField rollField = new TextField();
        rollField.setPromptText("Roll No");

        TextField nameField = new TextField();
        nameField.setPromptText("Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField collegeField = new TextField();
        collegeField.setPromptText("College");

        TextField teamField = new TextField();
        teamField.setPromptText("Team ID");

        grid.add(new Label("Roll No:"), 0, 0);
        grid.add(rollField, 1, 0);
        grid.add(new Label("Name:"), 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(new Label("Email:"), 0, 2);
        grid.add(emailField, 1, 2);
        grid.add(new Label("College:"), 0, 3);
        grid.add(collegeField, 1, 3);
        grid.add(new Label("Team ID:"), 0, 4);
        grid.add(teamField, 1, 4);

        dialog.getDialogPane().setContent(grid);

        // Convert result to Student object when Add is clicked
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                return new Student(
                        Integer.parseInt(rollField.getText()),
                        nameField.getText(),
                        emailField.getText(),
                        collegeField.getText(),
                        Integer.parseInt(teamField.getText())
                );
            }
            return null;
        });

        dialog.showAndWait().ifPresent(student -> {
        	if(studentDAO.checkDuplicate(student)) {
        		showAlert("Duplicate roll no not allowed!");
        		return;
        	}
            studentDAO.insert(student);
            loadStudents(); // refresh table
        });
    }

    @FXML
    private void updateStudent() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        
        if(selected == null) {
        	showAlert("Select a student to update!");
        	return;
        } else {
        	Dialog<Student> dialog = new Dialog<>();
            dialog.setTitle("Update Student");
            dialog.setHeaderText("Enter Student Details");

            // Add buttons
            ButtonType updateButtonType = new ButtonType("Update", ButtonBar.ButtonData.OK_DONE);
            dialog.getDialogPane().getButtonTypes().addAll(updateButtonType, ButtonType.CANCEL);

            // Create form layout
            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            
            Label rollField = new Label(Integer.toString(selected.getRoll_no()));

            TextField nameField = new TextField(selected.getName());
            TextField emailField = new TextField(selected.getEmail());
            TextField collegeField = new TextField(selected.getCollege());
            TextField teamField = new TextField(Integer.toString(selected.getTeam_id()));

            grid.add(new Label("Roll No:"), 0, 0);
            grid.add(rollField, 1, 0);
            grid.add(new Label("Name:"), 0, 1);
            grid.add(nameField, 1, 1);
            grid.add(new Label("Email:"), 0, 2);
            grid.add(emailField, 1, 2);
            grid.add(new Label("College:"), 0, 3);
            grid.add(collegeField, 1, 3);
            grid.add(new Label("Team ID:"), 0, 4);
            grid.add(teamField, 1, 4);

            dialog.getDialogPane().setContent(grid);
            
            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == updateButtonType) {
                    selected.setName(nameField.getText().trim());
                    selected.setEmail(emailField.getText().trim());
                    selected.setCollege(collegeField.getText().trim());
                    
                    String teamText = teamField.getText().trim();
                    if (!teamText.isEmpty()) {
                        selected.setTeam_id(Integer.parseInt(teamText));
                    }
                    return selected;
                }
                return null;
            });
            
            Optional<Student> result = dialog.showAndWait();
            
            if (result.isPresent()) {
                studentDAO.update(result.get());
                loadStudents();
            }
        }
    }

    @FXML
    private void deleteStudent() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            studentDAO.delete(selected.getRoll_no());
            loadStudents();
        } else {
            showAlert("Select a student to delete!");
        }
    }

    @FXML
    private void searchStudent() {
        String keyword = searchField.getText();
        if (keyword.isEmpty()) {
            loadStudents();
        } else {
            studentList = FXCollections.observableArrayList(studentDAO.searchByName(keyword));
            studentTable.setItems(studentList);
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
