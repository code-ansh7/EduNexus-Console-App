package app;

import auth.LoginManager;
import auth.SessionManager;
import navigation.DashboardRouter;
import utils.ConsoleUI;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;

        LoginManager loginManager = new LoginManager();
        DashboardRouter router = new DashboardRouter();

        ConsoleUI.showSplashScreen();
        while (keepRunning) {

            ConsoleUI.showWelcomeScreen();

            System.out.print("Enter your choice: ");
            String welcomeChoice = scanner.nextLine().trim();

            if (welcomeChoice.equals("2")) {
                keepRunning = false;
                break;
            }

            boolean loginSuccess = loginManager.login(scanner);

            if (loginSuccess) {
                String userId = SessionManager.getCurrentUserId();
                String role = SessionManager.getCurrentUserRole();

                router.routeToDashboard(role, userId, scanner);
                SessionManager.logout();
            } else {
                System.out.println("\n1. Try Again");
                System.out.println("2. Exit");
                System.out.print("\nEnter your choice: ");
                String choice = scanner.nextLine().trim();

                if (choice.equals("2")) {
                    keepRunning = false;
                }
            }
        }

        ConsoleUI.showExitMessage();
        scanner.close();
    }
}