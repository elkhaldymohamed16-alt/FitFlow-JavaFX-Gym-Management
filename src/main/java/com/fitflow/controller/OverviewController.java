package com.fitflow.controller;

import com.fitflow.model.Activity;
import com.fitflow.model.MembershipType;
import com.fitflow.model.Notification;
import com.fitflow.service.SystemOverviewService;
import com.fitflow.exception.FitFlowException;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.chart.PieChart;

import java.util.Map;
import java.util.stream.Collectors;

// controller for overview/dashboard view
public class OverviewController {
    @FXML private ListView<Notification> notificationListView;
    @FXML private ListView<Activity> activityListView;
    @FXML private Button deleteNotificationBtn;

    @FXML private Label totalMembersLabel;
    @FXML private Label activeMembersLabel;
    @FXML private Label activeCoachesLabel;
    @FXML private Label popularTypeLabel;
    @FXML private Label revenueLabel;
    @FXML private PieChart membershipChart;

    private SystemOverviewService overviewService;

    public void setOverviewService(SystemOverviewService overviewService) {
        System.out.println("[OverviewController] setOverviewService called!");
        this.overviewService = overviewService;
        initializeData();
        updateStats();
    }

    private void initializeData() {
        System.out.println("[OverviewController] initializeData called!");
        if (overviewService != null) {
            System.out.println("[OverviewController] Binding data to ListViews...");
            System.out.println("[OverviewController] Activities count: " + overviewService.getActivities().size());
            System.out.println("[OverviewController] Notifications count: " + overviewService.getNotifications().size());

            if (notificationListView != null) {
                notificationListView.setItems(overviewService.getNotifications());
            } else {
                System.err.println("[OverviewController] notificationListView is NULL!");
            }

            if (activityListView != null) {
                activityListView.setItems(overviewService.getActivities());
            } else {
                System.err.println("[OverviewController] activityListView is NULL!");
            }
        } else {
            System.err.println("[OverviewController] overviewService is NULL in initializeData!");
        }
    }

    @FXML
    public void initialize() {
        System.out.println("[OverviewController] Initialize method called!");
        System.out.println("[OverviewController] totalMembersLabel null? " + (totalMembersLabel == null));
        System.out.println("[OverviewController] activityListView null? " + (activityListView == null));
        System.out.println("[OverviewController] notificationListView null? " + (notificationListView == null));
        System.out.println("[OverviewController] deleteNotificationBtn null? " + (deleteNotificationBtn == null));

        if (deleteNotificationBtn != null) {
            deleteNotificationBtn.setOnAction(e -> handleDeleteNotification());
        }

        // Set custom cell factories for ListViews to properly display items
        if (activityListView != null) {
            activityListView.setCellFactory(param -> new javafx.scene.control.ListCell<Activity>() {
                @Override
                protected void updateItem(Activity item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        setText(item.toString());
                    }
                }
            });
        }

        if (notificationListView != null) {
            notificationListView.setCellFactory(param -> new javafx.scene.control.ListCell<Notification>() {
                @Override
                protected void updateItem(Notification item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        setText(item.toString());
                    }
                }
            });
        }
    }

    public void updateStats() {
        if (overviewService == null || overviewService.getStatisticsService() == null) {
            System.err.println("[OverviewController] Service is NULL, cannot update stats.");
            return;
        }

        System.out.println("[OverviewController] Updating dashboard statistics...");
        System.out.println("[OverviewController] Labels null check - totalMembers: " + (totalMembersLabel == null));

        try {
            long totalCount = overviewService.getStatisticsService().getTotalMembersCount();
            System.out.println("[OverviewController] Total members: " + totalCount);

            long activeCount = overviewService.getStatisticsService().getActiveMembersCount();
            System.out.println("[OverviewController] Active members: " + activeCount);

            long coachCount = overviewService.getStatisticsService().getCoachesCount();
            System.out.println("[OverviewController] Coaches: " + coachCount);

            Map<MembershipType, Long> counts = overviewService.getStatisticsService().getMembersCountByType();
            System.out.println("[OverviewController] Membership counts: " + counts);

            MembershipType popular = counts.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse(null);

            double revenue = overviewService.getStatisticsService().calculateTotalRevenue();
            System.out.println("[OverviewController] Revenue: $" + revenue);

            // Update UI on JavaFX thread
            Platform.runLater(() -> {
                try {
                    if (totalMembersLabel != null) {
                        totalMembersLabel.setText(String.valueOf(totalCount));
                    }
                    if (activeMembersLabel != null) {
                        activeMembersLabel.setText(String.valueOf(activeCount));
                    }
                    if (activeCoachesLabel != null) {
                        activeCoachesLabel.setText(String.valueOf(coachCount));
                    }
                    if (popularTypeLabel != null) {
                        popularTypeLabel.setText(popular != null ? popular.toString() : "N/A");
                    }
                    if (revenueLabel != null) {
                        revenueLabel.setText("$" + revenue);
                    }

                    // Update Chart
                    if (membershipChart != null && !counts.isEmpty()) {
                        ObservableList<PieChart.Data> chartData = FXCollections.observableArrayList(
                            counts.entrySet().stream()
                                .map(entry -> new PieChart.Data(entry.getKey().toString(), entry.getValue()))
                                .collect(Collectors.toList())
                        );
                        membershipChart.setData(chartData);
                        System.out.println("[OverviewController] Chart updated with " + chartData.size() + " entries.");
                    }

                    if (notificationListView != null) {
                        notificationListView.refresh();
                    }
                    if (activityListView != null) {
                        activityListView.refresh();
                    }
                    System.out.println("[OverviewController] UI update completed successfully.");
                } catch (Exception e) {
                    System.err.println("[OverviewController] Error in Platform.runLater: " + e.getMessage());
                    e.printStackTrace();
                }
            });

            System.out.println("[OverviewController] Statistics processing completed.");
        } catch (Exception e) {
            System.err.println("[OverviewController] Error fetching statistics: " + e.getMessage());
            e.printStackTrace();
            Platform.runLater(() -> {
                if (totalMembersLabel != null) totalMembersLabel.setText("Error");
                if (activeMembersLabel != null) activeMembersLabel.setText("Error");
                if (activeCoachesLabel != null) activeCoachesLabel.setText("Error");
                if (revenueLabel != null) revenueLabel.setText("Error");
            });
        }
    }

    private void handleDeleteNotification() {
        Notification selected = notificationListView.getSelectionModel().getSelectedItem();
        if (selected != null && overviewService != null) {
            overviewService.removeNotification(selected);
        }
    }
}
