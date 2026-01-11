package com.fitflow.controller;

import com.fitflow.service.MemberService;
import com.fitflow.service.CoachService;
import com.fitflow.service.SystemOverviewService;
import com.fitflow.util.MembershipExpirationWatcher;
import com.fitflow.util.SceneManager;
import com.fitflow.util.UserSession;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import java.io.IOException;

// Main controller that handles navigation and view switching
public class MainController {

    // FXML components
    @FXML private BorderPane mainRoot;
    @FXML private Label headerTitle;
    @FXML private Label userEmailLabel;
    @FXML private Button navOverviewBtn;
    @FXML private Button navMembersBtn;
    @FXML private Button navCoachesBtn;
    @FXML private Button logoutBtn;
    @FXML private StackPane contentArea;

    // services
    private MemberService memberService;
    private CoachService coachService;
    private SystemOverviewService overviewService;

    // utilities
    private MembershipExpirationWatcher expirationWatcher;
    private SceneManager sceneManager;

    // cached views and controllers
    private OverviewController overviewController;
    private Parent overviewView;

    private MembersController membersController;
    private Parent membersView;

    private CoachesController coachesController;
    private Parent coachesView;

    // inject services from Main class
    public void setServices(MemberService memberService, CoachService coachService, SystemOverviewService overviewService) {
        this.memberService = memberService;
        this.coachService = coachService;
        this.overviewService = overviewService;

        System.out.println("[MainDashboard] Setting up services and initial view...");

        // log system initialization
        addActivity("FitFlow System Initialized");
        if (UserSession.getInstance().getCurrentUser() != null) {
            addActivity("Admin " + UserSession.getInstance().getCurrentUser().getUsername() + " entered the dashboard.");
        }

        // show overview by default
        showOverviewSection();
    }

    public void setExpirationWatcher(MembershipExpirationWatcher expirationWatcher) {
        this.expirationWatcher = expirationWatcher;
    }

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    @FXML
    public void initialize() {
        // display logged-in user's email
        if (UserSession.getInstance().getCurrentUser() != null) {
            String email = UserSession.getInstance().getCurrentUser().getEmail();
            userEmailLabel.setText(email != null ? email : "");
        }

        // setup button actions with lambda expressions
        navOverviewBtn.setOnAction(e -> {
            System.out.println("[Navigation] Overview clicked.");
            showOverviewSection();
        });

        navMembersBtn.setOnAction(e -> {
            System.out.println("[Navigation] Members clicked.");
            showMemberSection();
        });

        navCoachesBtn.setOnAction(e -> {
            System.out.println("[Navigation] Coaches clicked.");
            showCoachSection();
        });

        logoutBtn.setOnAction(e -> handleLogout());
    }

    // show overview section
    private void showOverviewSection() {
        setActiveButton(navOverviewBtn);
        headerTitle.setText("System Overview & Statistics");

        // load overview view if first time
        if (overviewView == null) {
            try {
                System.out.println("[Loader] Loading Overview FXML...");
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/fitflow/view/overview.fxml"));
                overviewView = loader.load();
                overviewController = loader.getController();
                overviewController.setOverviewService(overviewService);

                contentArea.getChildren().add(overviewView);
            } catch (IOException e) {
                System.err.println("Could not load Overview view: " + e.getMessage());
            }
        }

        // show view and refresh stats
        bringToFront(overviewView);
        if (overviewController != null) {
            overviewController.updateStats();
        }
    }

    // show members section
    private void showMemberSection() {
        setActiveButton(navMembersBtn);
        headerTitle.setText("Members Management");

        if (membersView == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/fitflow/view/members.fxml"));
                membersView = loader.load();
                membersController = loader.getController();
                membersController.setMemberService(memberService);

                // Passing logic back to this controller (Callbacks)
                membersController.setActivityLogger(this::addActivity);
                membersController.setOnDataChanged(this::onDataChanged);

                contentArea.getChildren().add(membersView);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        bringToFront(membersView);
    }

    // show coaches section
    private void showCoachSection() {
        setActiveButton(navCoachesBtn);
        headerTitle.setText("Coaches Management");

        if (coachesView == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/fitflow/view/coaches.fxml"));
                coachesView = loader.load();
                coachesController = loader.getController();
                coachesController.setCoachService(coachService);
                coachesController.setActivityLogger(this::addActivity);

                contentArea.getChildren().add(coachesView);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        bringToFront(coachesView);
    }

    // manage view visibility in StackPane
    private void bringToFront(Parent view) {
        if (view != null) {
            // hide all views except the target
            contentArea.getChildren().forEach(child -> {
                boolean isTarget = (child == view);
                child.setVisible(isTarget);
                child.setManaged(isTarget);
            });
            view.toFront();
        }
    }

    // highlight active button in sidebar
    private void setActiveButton(Button activeBtn) {
        // clear active class from all buttons
        navOverviewBtn.getStyleClass().remove("sidebar-button-active");
        navMembersBtn.getStyleClass().remove("sidebar-button-active");
        navCoachesBtn.getStyleClass().remove("sidebar-button-active");

        // apply to current button
        activeBtn.getStyleClass().add("sidebar-button-active");
    }

    // handle logout
    private void handleLogout() {
        System.out.println("[Main] Logging out and clearing session...");
        UserSession.getInstance().logout();
        if (sceneManager != null) {
            sceneManager.showLogin();
        }
    }

    // log activity
    public void addActivity(String description) {
        if (overviewService != null) {
            overviewService.addActivity(description);
        }
    }

    // add notification
    public void addNotification(String message) {
        if (overviewService != null) {
            overviewService.addNotification(message);
        }
    }

    // called when data is modified to refresh views
    private void onDataChanged() {
        System.out.println("[Update] Data modified. Refreshing stats and triggering Thread scan...");
        if (overviewController != null) {
            overviewController.updateStats();
        }
        if (expirationWatcher != null) {
            expirationWatcher.triggerScan();
        }
    }
}