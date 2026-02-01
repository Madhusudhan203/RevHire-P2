package com.revhire.ui;

import com.revhire.controller.AuthController;
import com.revhire.controller.JobSeekerController;
import com.revhire.controller.NotificationController;
import com.revhire.exception.BusinessException;
import com.revhire.model.Application;
import com.revhire.model.Job;
import com.revhire.model.Notification;
import com.revhire.model.Resume;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class JobSeekerMenu {

    @Autowired
    private JobSeekerController jobSeekerController;

    @Autowired
    private NotificationController notificationController;

    @Autowired
    private AuthController authController;

    private final Scanner scanner = new Scanner(System.in);

    public void displayMenu(int userId) {
        while (true) {
            System.out.println("\n=== JOB SEEKER DASHBOARD ===");
            System.out.println("1. View Jobs");
            System.out.println("2. Search Jobs");
            System.out.println("3. Apply Job");
            System.out.println("4. View My Applications");
            System.out.println("5. Withdraw Application");
            System.out.println("6. Create / Update Resume");
            System.out.println("7. View Notifications");
            System.out.println("8. Change Password");
            System.out.println("9. Logout");
            System.out.print("Enter choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            if (choice == 9) break;

            switch (choice) {
                case 1 -> viewAllJobs();
                case 2 -> handleJobSearch();
                case 3 -> handleApplyJob(userId);
                case 4 -> handleViewApplications(userId);
                case 5 -> handleWithdrawApplication(userId);
                case 6 -> handleResumeBuilding(userId);
                case 7 -> handleNotifications(userId);
                case 8 -> handleChangePassword(userId);
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void viewAllJobs() {
        System.out.println("\n--- All Available Jobs ---");
        List<Job> jobs = jobSeekerController.searchJobs("", "", null, null);
        if (jobs.isEmpty()) System.out.println("No jobs available.");
        else jobs.forEach(System.out::println);
    }

    private void handleJobSearch() {
        System.out.println("\n--- Job Search ---");
        System.out.print("Enter Job Role (press Enter to skip): ");
        String role = scanner.nextLine();

        System.out.print("Enter Location (press Enter to skip): ");
        String location = scanner.nextLine();

        System.out.print("Enter Company Name (press Enter to skip): ");
        String company = scanner.nextLine();

        System.out.print("Enter Max Experience years (or 0 to skip): ");
        String expInput = scanner.nextLine();
        Integer experience = (expInput.isBlank() || expInput.equals("0")) ? null : Integer.parseInt(expInput);

        // Call controller with all 4 parameters
        List<Job> jobs = jobSeekerController.searchJobs(role, location, experience, company);

        if (jobs.isEmpty()) {
            System.out.println("No matching jobs found.");
        } else {
            System.out.println("\n--- Search Results ---");
            System.out.printf("%-5s | %-20s | %-15s | %-10s%n", "ID", "Title", "Location", "Exp Req");
            System.out.println("-------------------------------------------------------------");

            // FIX: Change getJobId() to getId() and getJobTitle() to getTitle()
            jobs.forEach(job -> System.out.printf("%-5d | %-20s | %-15s | %-10d%n",
                    job.getId(),
                    job.getTitle(),
                    job.getLocation(),
                    job.getExperienceRequired()));
        }
    }

    private void handleApplyJob(int userId) {
        try {
            System.out.print("Enter Job ID to apply: ");
            int jobId = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter Cover Letter: ");
            String coverLetter = scanner.nextLine();

            if (jobSeekerController.applyJob(jobId, userId, coverLetter)) {
                System.out.println("Application submitted successfully!");
            }
        } catch (BusinessException e) {
            // Displays: "You have already applied for this job..."
            System.err.println("\n[ERROR] " + e.getUserMessage());
        } catch (Exception e) {
            System.err.println("\n[ERROR] An unexpected error occurred.");
        }
    }


    private void handleViewApplications(int userId) {
        System.out.println("\n--- Your Applications ---");
        List<Application> apps = jobSeekerController.viewApplications(userId);
        if (apps.isEmpty()) System.out.println("No applications found.");
        else apps.forEach(System.out::println);
    }

    private void handleWithdrawApplication(int userId) {
        try {
            System.out.print("Enter Application ID to withdraw: ");
            int appId = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter reason for withdrawal: ");
            String reason = scanner.nextLine();
            boolean success = jobSeekerController.withdrawApplication(appId, userId, reason);
            if (success) {
                System.out.println("Success: Application #" + appId + " has been withdrawn.");
            } else {
                System.out.println("Error: Could not withdraw. Ensure the Application ID belongs to you.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a numeric Application ID.");
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }

    private void handleResumeBuilding(int userId) {
        System.out.println("\n--- Build/Update Resume ---");
        System.out.print("Objective: "); String obj = scanner.nextLine();
        System.out.print("Education: "); String edu = scanner.nextLine();
        System.out.print("Experience: "); String exp = scanner.nextLine();
        System.out.print("Skills: "); String skills = scanner.nextLine();
        System.out.print("Projects: "); String proj = scanner.nextLine();

        Resume resume = new Resume(userId, obj, edu, exp, skills, proj);
        if (jobSeekerController.saveResume(resume)) {
            System.out.println("Resume saved successfully!");
        }
    }

    private void handleNotifications(int userId) {
        System.out.println("\n--- Your Notifications ---");

        // 1. Fetch the notifications first
        List<Notification> notifications = notificationController.getNotifications(userId);

        // 2. Check if the list is empty
        if (notifications == null || notifications.isEmpty()) {
            System.out.println("No notifications found.");
        } else {
            // 3. Display the notifications and mark them as read
            notifications.forEach(n -> {
                System.out.println(n);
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