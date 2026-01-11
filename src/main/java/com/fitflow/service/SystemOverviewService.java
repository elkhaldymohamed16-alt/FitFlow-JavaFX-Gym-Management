package com.fitflow.service;

import com.fitflow.model.Activity;
import com.fitflow.model.Notification;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

// service to manage system activities and notifications
public class SystemOverviewService {
    private final ObservableList<Activity> activities = FXCollections.observableArrayList();
    private final ObservableList<Notification> notifications = FXCollections.observableArrayList();
    private final StatisticsService statisticsService;

    public SystemOverviewService(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
        addActivity("FitFlow System Started");
    }

    // add activity to the list (max 3)
    public void addActivity(String description) {
        System.out.println("[SystemOverviewService] Logging Activity: " + description);
        Activity activity = new Activity(description);
        if (Platform.isFxApplicationThread()) {
            activities.add(0, activity);
            if (activities.size() > 3) activities.remove(3);
        } else {
            Platform.runLater(() -> {
                activities.add(0, activity);
                if (activities.size() > 3) activities.remove(3);
            });
        }
    }

    // add notification to the list
    public void addNotification(String message) {
        System.out.println("[SystemOverviewService] Triggering Notification: " + message);
        Notification notification = new Notification(message);
        if (Platform.isFxApplicationThread()) {
            if (!notifications.contains(notification)) {
                notifications.add(notification);
            }
        } else {
            Platform.runLater(() -> {
                if (!notifications.contains(notification)) {
                    notifications.add(notification);
                }
            });
        }
    }

    // remove notification from list
    public void removeNotification(Notification notification) {
        Platform.runLater(() -> {
            notifications.remove(notification);
            addActivity("Notification cleared");
        });
    }

    public ObservableList<Activity> getActivities() {
        return activities;
    }

    public ObservableList<Notification> getNotifications() {
        return notifications;
    }

    public StatisticsService getStatisticsService() {
        return statisticsService;
    }
}
