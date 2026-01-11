package com.fitflow.controller;

import com.fitflow.model.Member;
import com.fitflow.model.MembershipType;
import com.fitflow.service.MemberService;
import com.fitflow.exception.FitFlowException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.UUID;
import java.util.function.Consumer;

// controller for members management view
public class MembersController {
    @FXML private TableView<Member> memberTable;
    @FXML private TableColumn<Member, String> memberIdCol;
    @FXML private TableColumn<Member, String> memberNameCol;
    @FXML private TableColumn<Member, String> memberPhoneCol;
    @FXML private TableColumn<Member, MembershipType> memberTypeCol;
    @FXML private TableColumn<Member, LocalDate> memberStartCol;
    @FXML private TableColumn<Member, LocalDate> memberEndCol;

    @FXML private TextField memberNameField;
    @FXML private TextField memberPhoneField;
    @FXML private ComboBox<MembershipType> memberTypeComboBox;
    @FXML private DatePicker memberStartDatePicker;
    @FXML private DatePicker memberEndDatePicker;
    @FXML private Button memberAddBtn;
    @FXML private Button memberUpdateBtn;
    @FXML private Button memberDeleteBtn;
    @FXML private Button memberClearBtn;

    private MemberService memberService;
    private ObservableList<Member> memberList = FXCollections.observableArrayList();
    private Consumer<String> activityLogger;
    private Runnable onDataChanged;

    public void setMemberService(MemberService memberService) {
        this.memberService = memberService;
        loadMembers();
    }

    public void setActivityLogger(Consumer<String> activityLogger) {
        this.activityLogger = activityLogger;
    }

    public void setOnDataChanged(Runnable onDataChanged) {
        this.onDataChanged = onDataChanged;
    }

    @FXML
    public void initialize() {
        // setup table columns
        memberIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        memberNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        memberPhoneCol.setCellValueFactory(new PropertyValueFactory<>("phone"));
        memberTypeCol.setCellValueFactory(new PropertyValueFactory<>("membershipType"));
        memberStartCol.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        memberEndCol.setCellValueFactory(new PropertyValueFactory<>("endDate"));

        // populate membership type combo box
        memberTypeComboBox.setItems(FXCollections.observableArrayList(MembershipType.values()));

        // listen for table row selection
        memberTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                populateMemberFields(newSelection);
            }
        });

        // set button actions
        memberAddBtn.setOnAction(e -> handleAddMember());
        memberUpdateBtn.setOnAction(e -> handleUpdateMember());
        memberDeleteBtn.setOnAction(e -> handleDeleteMember());
        memberClearBtn.setOnAction(e -> handleClearMemberFields());
    }

    // load members from database
    private void loadMembers() {
        try {
            if (memberService != null) {
                memberList.setAll(memberService.getAllMembers());
                memberTable.setItems(memberList);
            }
        } catch (FitFlowException e) {
            showAlert("Error", "Could not load members: " + e.getMessage());
        }
    }

    private void populateMemberFields(Member member) {
        memberNameField.setText(member.getName());
        memberPhoneField.setText(member.getPhone());
        memberTypeComboBox.setValue(member.getMembershipType());
        memberStartDatePicker.setValue(member.getStartDate());
        memberEndDatePicker.setValue(member.getEndDate());
    }

    private void handleAddMember() {
        try {
            if (memberNameField.getText().isEmpty() || memberTypeComboBox.getValue() == null || memberStartDatePicker.getValue() == null || memberEndDatePicker.getValue() == null) {
                showAlert("Warning", "Please fill in all required fields.");
                return;
            }
            if (memberEndDatePicker.getValue().isBefore(memberStartDatePicker.getValue())) {
                showAlert("Warning", "End date cannot be before start date.");
                return;
            }
            Member member = new Member(
                    UUID.randomUUID().toString().substring(0, 8),
                    memberNameField.getText(),
                    memberPhoneField.getText(),
                    memberTypeComboBox.getValue(),
                    memberStartDatePicker.getValue(),
                    memberEndDatePicker.getValue()
            );
            memberService.addMember(member);
            logActivity("New member added: " + member.getName());
            loadMembers();
            notifyDataChanged();
            handleClearMemberFields();
        } catch (Exception e) {
            showAlert("Error", "Could not add member: " + e.getMessage());
        }
    }

    private void handleUpdateMember() {
        Member selected = memberTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Warning", "Please select a member to update.");
            return;
        }
        try {
            if (memberEndDatePicker.getValue().isBefore(memberStartDatePicker.getValue())) {
                showAlert("Warning", "End date cannot be before start date.");
                return;
            }
            selected.setName(memberNameField.getText());
            selected.setPhone(memberPhoneField.getText());
            selected.setMembershipType(memberTypeComboBox.getValue());
            selected.setStartDate(memberStartDatePicker.getValue());
            selected.setEndDate(memberEndDatePicker.getValue());

            memberService.updateMember(selected);
            logActivity("Member updated: " + selected.getName());
            loadMembers();
            notifyDataChanged();
        } catch (Exception e) {
            showAlert("Error", "Could not update member: " + e.getMessage());
        }
    }

    private void handleDeleteMember() {
        Member selected = memberTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Warning", "Please select a member to delete.");
            return;
        }
        try {
            String name = selected.getName();
            memberService.deleteMember(selected.getId());
            logActivity("Member deleted: " + name);
            loadMembers();
            notifyDataChanged();
            handleClearMemberFields();
        } catch (Exception e) {
            showAlert("Error", "Could not delete member: " + e.getMessage());
        }
    }

    private void handleClearMemberFields() {
        memberNameField.clear();
        memberPhoneField.clear();
        memberTypeComboBox.setValue(null);
        memberStartDatePicker.setValue(null);
        memberEndDatePicker.setValue(null);
        memberTable.getSelectionModel().clearSelection();
    }

    private void logActivity(String msg) {
        if (activityLogger != null) activityLogger.accept(msg);
    }

    private void notifyDataChanged() {
        if (onDataChanged != null) onDataChanged.run();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
