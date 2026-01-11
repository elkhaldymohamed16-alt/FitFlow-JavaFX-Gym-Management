package com.fitflow.util;

import com.fitflow.controller.MainController;
import com.fitflow.service.AuthService;
import com.fitflow.service.MemberService;
import com.fitflow.service.CoachService;
import com.fitflow.service.SystemOverviewService;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

// manages scene transitions in the application
public class SceneManager {
    private final Stage primaryStage;
    private final AuthService authService;
    private final MemberService memberService;
    private final CoachService coachService;
    private final SystemOverviewService overviewService;
    private final MembershipExpirationWatcher expirationWatcher;

    public SceneManager(Stage primaryStage, AuthService authService, MemberService memberService, 
                        CoachService coachService, SystemOverviewService overviewService, 
                        MembershipExpirationWatcher expirationWatcher) {
        this.primaryStage = primaryStage;
        this.authService = authService;
        this.memberService = memberService;
        this.coachService = coachService;
        this.overviewService = overviewService;
        this.expirationWatcher = expirationWatcher;
    }

    public void showLogin() {
        loadScene("/com/fitflow/view/Login.fxml", "Login - FitFlow");
    }

    public void showRegister() {
        loadScene("/com/fitflow/view/Register.fxml", "Register - FitFlow");
    }

    public void showMainView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/fitflow/view/main-view.fxml"));
            Parent root = loader.load();
            MainController controller = loader.getController();
            
            controller.setServices(memberService, coachService, overviewService);
            controller.setExpirationWatcher(expirationWatcher);
            controller.setSceneManager(this);
            expirationWatcher.setController(controller);

            primaryStage.setTitle("FitFlow Gym Management");
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadScene(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            
            // Inject dependencies into controllers if needed
            Object controller = loader.getController();
            if (controller instanceof com.fitflow.controller.LoginController) {
                ((com.fitflow.controller.LoginController) controller).setAuthService(authService);
                ((com.fitflow.controller.LoginController) controller).setSceneManager(this);
            } else if (controller instanceof com.fitflow.controller.RegisterController) {
                ((com.fitflow.controller.RegisterController) controller).setAuthService(authService);
                ((com.fitflow.controller.RegisterController) controller).setSceneManager(this);
            }

            primaryStage.setTitle(title);
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
