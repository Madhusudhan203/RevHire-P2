package com.revhire.ui;

import com.revhire.controller.AuthController;
import com.revhire.controller.EmployerController;
import com.revhire.controller.NotificationController;
import com.revhire.model.Application;
import com.revhire.model.Notification;
import com.revhire.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class EmployerMenu {

    @Autowired
    private EmployerController employerController;

    @Autowired
    private NotificationController notificationController;

    @Autowired
    private AuthController authController;

    private final Scanner scanner = new Scanner(System.in);

    public void displayMenu(int userId) {
        while (true) {
            System.out.println("\n=== EMPLOYER DASHBOARD ===");
            System.out.println("1. Register Company");
            System.out.println("2. Post Job");
            System.out.println("3. View Applicants");
            System.out.println("4. Shortlist / Reject Application");
            System.out.println("5. View Notifications");
            System.out.println("6. Change Password");
            System.out.println("7. Logout");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            if (choice == 7) break;

            switch (choice) {
                case 1 -> handleRegisterCompany(userId);
                case 2 -> handlePostJob(userId);
                case 3 -> handleViewApplicants(userId);
                case 4 -> handleApplicationAction();
                case 5 -> handleNotifications(userId);
                case 6 -> handleChangePassword(userId);
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void handleRegisterCompany(int userId) {
        System.out.println("\n--- Register Company ---");
        System.out.print("Company Name: "); String name = scanner.nextLine();
        System.out.print("Industry: "); String industry = scanner.nextLine();
        System.out.print("Company Size (employees): "); int size = Integer.parseInt(scanner.nextLine());
        System.out.print("Description: "); String desc = scanner.nextLine();
        System.out.print("Website: "); String website = scanner.nextLine();
        System.out.print("Location: "); String location = scanner.nextLine();

        try {
            if (employerController.registerCompany(userId, name, industry, size, desc, website, location)) {
                System.out.println("Company registered successfully!");
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void handlePostJob(int userId) {
        if (!employerController.isCompanyRegistered(userId)) {
            System.out.println("Please register your company (Option 1) before posting a job.");
            return;
        }

        System.out.println("\n--- Post a New Job ---");
        System.out.print("Job Title: "); String title = scanner.nextLine();
        System.out.print("Description: "); String desc = scanner.nextLine();
        System.out.print("Required Skills (comma separated): "); String skills = scanner.nextLine();
        System.out.print("Experience Required (Years): "); int exp = Integer.parseInt(scanner.nextLine());
        System.out.print("Education Required: "); String edu = scanner.nextLine();
        System.out.print("Location: "); String loc = scanner.nextLine();
        System.out.print("Min Salary: "); int minSal = Integer.parseInt(scanner.nextLine());
        System.out.print("Max Salary: "); int maxSal = Integer.parseInt(scanner.nextLine());
        System.out.print("Job Type (Full-time/Part-time): "); String type = scanner.nextLine();
        System.out.print("Deadline (YYYY-MM-DD): "); String deadline = scanner.nextLine();

        try {
            if (employerController.postJob(userId, title, desc, skills, exp, edu, loc, minSal, maxSal, type, deadline)) {
                System.out.println("Job posted successfully!");
            }
        } catch (Exception e) {
            System.err.println("Failed to post job: " + e.getMessage());
        }
    }

    private void handleViewApplicants(int userId) {
        System.out.println("\n--- All Applicants ---");
        List<Application> applicants = employerController.viewApplicants(userId);
        if (applicants.isEmpty()) {
            System.out.println("No applications received yet.");
        } else {
            applicants.forEach(System.out::println);
        }
    }

    private void handleApplicationAction() {
        System.out.print("Enter Application ID to take action: ");
        int appId = Integer.parseInt(scanner.nextLine());
        System.out.println("Choose Status: 1. SHORTLISTED  2. REJECTED");
        String statusChoice = scanner.nextLine();
        String status = statusChoice.equals("1") ? "SHORTLISTED" : "REJECTED";

        System.out.print("Enter Feedback/Comment: ");
        String comment = scanner.nextLine();

        if (employerController.updateApplicationStatus(appId, status, comment)) {
            System.out.println("Application #" + appId + " updated to " + status);
        } else {
            System.out.println("Failed to update status.");
        }
    }

    private void handleNotifications(int userId) {
        System.out.println("\n--- Your Notifications ---");
        List<Notification> notifications = notificationController.getNotifications(userId);

        if (notifications.isEmpty()) {
            System.out.println("No notifications found.");
        } else {
            notifications.forEach(n -> {
                System.out.println("[" + n.getCreatedAt() + "] " + n.getMessage());
                notificationController.markAsRead(n.getNotificationId());
            });
        }
    }

    private void handleChangePassword(int userId) {
        System.out.print("Enter Old Password: ");
        String oldPwd = scanner.nextLine();
        System.out.print("Enter New Password: ");
        String newPwd = scanner.nextLine();
        System.out.print("Confirm New Password: ");
        String confirmPwd = scanner.nextLine();

        try {
            if (authController.changePassword(userId, oldPwd, newPwd, confirmPwd)) {
                System.out.println("Password changed successfully!");
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}


