package utils;

import java.util.Scanner;

public class ConsoleUI {

  public static void clearScreen() {
    System.out.println();
  }

  public static void showSplashScreen() {
    clearScreen();
    System.out.println("  ╔══════════════════════════════════════════════════╗");
    System.out.println("  ║          _____    _   _  _____  _   _            ║");
    System.out.println("  ║         |  ___|  | | | ||_   _|| \\ | |          ║");
    System.out.println("  ║         | |__    | | | |  | |  |  \\| |          ║");
    System.out.println("  ║         |  __|   | | | |  | |  | . ` |           ║");
    System.out.println("  ║         | |___   | |_| | _| |_ | |\\  |          ║");
    System.out.println("  ║         |_____|   \\___/ |_____||_| \\_|         ║");
    System.out.println("  ║        Smart School Management System            ║");
    System.out.println("  ╚══════════════════════════════════════════════════╝");
    System.out.println("              Loading... Please wait!");
    try {
      Thread.sleep(1200);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

  public static void showWelcomeScreen() {
    clearScreen();
    System.out.println("  ╔══════════════════════════════════════════════════╗");
    System.out.println("  ║           Welcome to EduNexus 🎓                 ║");
    System.out.println("  ║     Your Smart School Management System          ║");
    System.out.println("  ╚══════════════════════════════════════════════════╝");
    System.out.println("  ┌──────────────────────────────────────────────────┐");
    System.out.println("  │  1. Login                                        │");
    System.out.println("  │  2. Exit                                         │");
    System.out.println("  └──────────────────────────────────────────────────┘");
  }

  public static void showExitMessage() {
    clearScreen();
    System.out.println("  ╔══════════════════════════════════════════════════╗");
    System.out.println("  ║          Thank you for using EduNexus!           ║");
    System.out.println("  ║              Have a great day! 👋                ║");
    System.out.println("  ╚══════════════════════════════════════════════════╝");
  }

  public static void showLoginHeader() {
    clearScreen();
    System.out.println("  ╔══════════════════════════════════════════════════╗");
    System.out.println("  ║                   🔐 LOGIN                       ║");
    System.out.println("  ╚══════════════════════════════════════════════════╝");
  }

  public static void showStudentDashboardHeader(String name) {
    clearScreen();
    System.out.println("  ╔══════════════════════════════════════════════════╗");
    System.out.println("  ║        🎓 STUDENT DASHBOARD                      ║");
    System.out.println("  ║        Welcome, " + padRight(name, 33) + " ║");
    System.out.println("  ╚══════════════════════════════════════════════════╝");
  }

  public static void showTeacherDashboardHeader(String name) {
    clearScreen();
    System.out.println("  ╔══════════════════════════════════════════════════╗");
    System.out.println("  ║        👨‍🏫 TEACHER DASHBOARD                      ║");
    System.out.println("  ║        Welcome, " + padRight(name, 33) + " ║");
    System.out.println("  ╚══════════════════════════════════════════════════╝");
  }

  public static void showAdminDashboardHeader(String name) {
    clearScreen();
    System.out.println("  ╔══════════════════════════════════════════════════╗");
    System.out.println("  ║        ⚙️  ADMIN DASHBOARD                       ║");
    System.out.println("  ║        Welcome, " + padRight(name, 33) + " ║");
    System.out.println("  ╚══════════════════════════════════════════════════╝");
  }

  public static void printSuccess(String message) {
    System.out.println("  ✅ " + message);
  }

  public static void printError(String message) {
    System.out.println("  ❌ " + message);
  }

  public static void printInfo(String message) {
    System.out.println("  ℹ️  " + message);
  }

  public static void printWarning(String message) {
    System.out.println("  ⚠️  " + message);
  }

  public static void printHeader(String title) {
    System.out.println("  ┌──────────────────────────────────────────────────┐");
    System.out.println("  │  " + padRight(title, 48) + "│");
    System.out.println("  └──────────────────────────────────────────────────┘");
  }

  public static void printBox(String content) {
    System.out.println("  │ " + padRight(content, 48) + "│");
  }

  public static void pressEnterToContinue(Scanner scanner) {
    System.out.println("  Press Enter to continue...");
    scanner.nextLine();
  }

  public static void pressEnterToContinue() {
    System.out.println("  Press Enter to continue...");
    try {
      System.in.read();
    } catch (java.io.IOException e) {
      Thread.currentThread().interrupt();
    }
  }

  private static String padRight(String s, int n) {
    if (s == null) {
      s = "";
    }
    if (s.length() >= n) {
      return s.substring(0, n);
    }
    return s + " ".repeat(n - s.length());
  }
}