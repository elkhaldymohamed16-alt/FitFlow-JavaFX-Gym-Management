package com.fitflow;

import com.fitflow.controller.MainController;
import com.fitflow.dao.MemberDAO;
import com.fitflow.dao.PostgreSQLMemberDAO;
import com.fitflow.dao.PostgreSQLCoachDAO;
import com.fitflow.dao.PostgreSQLUserDAO;
import com.fitflow.dao.CoachDAO;
import com.fitflow.dao.UserDAO;
import com.fitflow.service.MemberService;
import com.fitflow.service.CoachService;
import com.fitflow.service.StatisticsService;
import com.fitflow.service.AuthService;
import com.fitflow.service.SystemOverviewService;
import com.fitflow.util.MembershipExpirationWatcher;
import com.fitflow.util.SceneManager;
import com.fitflow.config.DatabaseConfig;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    private MembershipExpirationWatcher expirationWatcher;

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Trigger database initialization
        DatabaseConfig.getConnection().close();

        // Initialize layers with PostgreSQL
        MemberDAO memberDAO = new PostgreSQLMemberDAO();
        CoachDAO coachDAO = new PostgreSQLCoachDAO();
        UserDAO userDAO = new PostgreSQLUserDAO();
        
        MemberService memberService = new MemberService(memberDAO);
        CoachService coachService = new CoachService(coachDAO);
        StatisticsService statisticsService = new StatisticsService(memberDAO, coachDAO);
        SystemOverviewService overviewService = new SystemOverviewService(statisticsService);
        AuthService authService = new AuthService(userDAO);
        
        expirationWatcher = new MembershipExpirationWatcher(memberService);

        // Initialize SceneManager
        SceneManager sceneManager = new SceneManager(
                primaryStage, authService, memberService, coachService, overviewService, expirationWatcher
        );

        // Start background thread
        Thread watcherThread = new Thread(expirationWatcher);
        watcherThread.setDaemon(true);
        watcherThread.start();

        // Show Login Screen
        sceneManager.showLogin();
    }

    @Override
    public void stop() {
        if (expirationWatcher != null) {
            expirationWatcher.stop();
        }
        DatabaseConfig.closeDataSource();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
