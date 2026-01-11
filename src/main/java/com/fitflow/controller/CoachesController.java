package com.fitflow.controller;

import com.fitflow.model.Coach;
import com.fitflow.service.CoachService;
import com.fitflow.exception.FitFlowException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.UUID;
import java.util.function.Consumer;

// controller for coaches management view
public class CoachesController {
    @FXML private TableView<Coach> coachTable;
    @FXML private TableColumn<Coach, String> coachIdCol;
    @FXML private TableColumn<Coach, String> coachNameCol;
    @FXML private TableColumn<Coach, String> coachSpecialtyCol;
    @FXML private TableColumn<Coach, String> coachPhoneCol;

    @FXML private TextField coachNameField;
    @FXML private TextField coachSpecialtyField;
    @FXML private TextField coachPhoneField;
    @FXML private Button coachAddBtn;
    @FXML private Button coachUpdateBtn;
    @FXML private Button coachDeleteBtn;
    @FXML private Button coachClearBtn;

    private CoachService coachService;
    private ObservableList<Coach> coachList = FXCollections.observableArrayList();
    private Consumer<String> activityLogger;

    public void setCoachService(CoachService coachService) {
        this.coachService = coachService;
        loadCoaches();
    }

    public void setActivityLogger(Consumer<String> activityLogger) {
        this.activityLogger = activityLogger;
    }

    @FXML
    public void initialize() {
        // setup table columns
        coachIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        coachNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        coachSpecialtyCol.setCellValueFactory(new PropertyValueFactory<>("specialty"));
        coachPhoneCol.setCellValueFactory(new PropertyValueFactory<>("phone"));

        // listen for table row selection
        coachTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                populateCoachFields(newSelection);
            }
        });

        coachAddBtn.setOnAction(e -> handleAddCoach());
        coachUpdateBtn.setOnAction(e -> handleUpdateCoach());
        coachDeleteBtn.setOnAction(e -> handleDeleteCoach());
        coachClearBtn.setOnAction(e -> handleClearCoachFields());
    }

    private void loadCoaches() {
        try {
            if (coachService != null) {
                coachList.setAll(coachService.getAllCoaches());
                coachTable.setItems(coachList);
            }
        } catch (FitFlowException e) {
            showAlert("Error", "Could not load coaches: " + e.getMessage());
        }
    }

    private void populateCoachFields(Coach coach) {
        coachNameField.setText(coach.getName());
        coachSpecialtyField.setText(coach.getSpecialty());
        coachPhoneField.setText(coach.getPhone());
    }

    private void handleAddCoach() {
        try {
            if (coachNameField.getText().isEmpty() || coachSpecialtyField.getText().isEmpty()) {
                showAlert("Warning", "Please fill in all required fields.");
                return;
            }
            Coach coach = new Coach(
                    UUID.randomUUID().toString().substring(0, 8),
                    coachNameField.getText(),
                    coachSpecialtyField.getText(),
                    coachPhoneField.getText()
            );
            coachService.addCoach(coach);
            logActivity("New coach added: " + coach.getName());
            loadCoaches();
            handleClearCoachFields();
        } catch (Exception e) {
            showAlert("Error", "Could not add coach: " + e.getMessage());
        }
    }

    private void handleUpdateCoach() {
        Coach selected = coachTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Warning", "Please select a coach to update.");
            return;
        }
        try {
            selected.setName(coachNameField.getText());
            selected.setSpecialty(coachSpecialtyField.getText());
            selected.setPhone(coachPhoneField.getText());

            coachService.updateCoach(selected);
            logActivity("Coach updated: " + selected.getName());
            loadCoaches();
        } catch (Exception e) {
            showAlert("Error", "Could not update coach: " + e.getMessage());
        }
    }

    private void handleDeleteCoach() {
        Coach selected = coachTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Warning", "Please select a coach to delete.");
            return;
        }
        try {
            String name = selected.getName();
            coachService.deleteCoach(selected.getId());
            logActivity("Coach deleted: " + name);
            loadCoaches();
            handleClearCoachFields();
        } catch (Exception e) {
            showAlert("Error", "Could not delete coach: " + e.getMessage());
        }
    }

    private void handleClearCoachFields() {
        coachNameField.clear();
        coachSpecialtyField.clear();
        coachPhoneField.clear();
        coachTable.getSelectionModel().clearSelection();
    }

    private void logActivity(String msg) {
        if (activityLogger != null) activityLogger.accept(msg);
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
