package com.revhire.ui;
import com.revhire.exception.*;
import com.revhire.controller.AuthController;
import com.revhire.model.User;
import com.revhire.util.ValidationUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.Scanner;

@Component
public class MainMenu {

    @Autowired
    private AuthController authController;

    @Autowired
    private JobSeekerMenu jobSeekerMenu;

    @Autowired
    private EmployerMenu employerMenu;
    String menu;
    private final Scanner scanner = new Scanner(System.in);
    public void displayMainMenu() {
        while (true) {
            System.out.println("\n******WELCOME TO JOB PORTAL*****");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Forgot password");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            try {
                String choice = scanner.nextLine();

                switch (choice) {
                    case "1" -> {
                        System.out.println("\nRegister As:");
                        System.out.println("1. Job Seeker");
                        System.out.println("2. Employer");
                        System.out.print("Choice: ");

                        menu = scanner.nextLine();
                        try {
                            if (menu.equals("1")) {
                                handleRegistration("JOB_SEEKER");
                            } else if (menu.equals("2")) {
                                handleRegistration("EMPLOYER");
                            } else {
                                System.out.println("Invalid choice. Returning to main menu.");
                            }
                        } catch (BusinessException e) {
                            // USER FRIENDLY MESSAGE
                            System.out.println(e.getUserMessage());

                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());

                        } catch (Exception e) {
                            System.out.println("Something went wrong. Please try again.");
                        }
                    }
                    case "2" -> handleLogin();
                    case "3" -> handleForgotPassword();
                    case "4" -> {
                        System.out.println("Exiting... Thank you for using RevHire!");
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            }
            catch(Exception e) {
                System.out.println("Something went wrong. Please try again.");
            }

        }
    }

    private void handleRegistration(String role) {
        try {
            System.out.println("\n--- " + role.replace("_", " ") + " Registration ---");
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();

            // 1. Validate Email Format
            if (!ValidationUtil.isValidEmail(email)) {
                System.err.println("Registration failed: Invalid email format.");
                return; // Exit registration and return to menu
            }

            System.out.print("Enter Password: ");
            String password = scanner.nextLine();

            if (!ValidationUtil.isStrongPassword(password)) {
                System.err.println("Registration failed: Password must be at least 8 characters long and contain both letters and numbers.");
                return;
            }

            System.out.print("Re-type Password: ");
            String rePass = scanner.nextLine();

            if (!password.equals(rePass)) {
                System.err.println("Registration failed: Passwords do not match.");
                return;
            }

            String question = "What is your School name?";
            System.out.println("Security Question: " + question);
            System.out.print("Security Answer: ");
            String answer = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(answer)) {
                System.err.println("Registration failed: Security answer cannot be empty.");
                return;
            }


            boolean success;
            if ("JOB_SEEKER".equals(role)) {
                success = authController.registerJobSeeker(email, password, rePass, question, answer);
            } else {
                success = authController.registerEmployer(email, password, rePass, question, answer);
            }

            if (success) {
                System.out.println(role.replace("_", " ") + " registration successful! Please login.");
            }
        }
        catch (BusinessException e) {
            // USER FRIENDLY MESSAGE
            System.out.println(e.getUserMessage());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            System.out.println("Something went wrong. Please try again.");
        }
    }

    private void handleLogin() {
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        try {
            User user = authController.login(email, password);
            System.out.println("Login Successful! Welcome, " + email);

            if ("JOB_SEEKER".equalsIgnoreCase(user.getRole())) {
                jobSeekerMenu.displayMenu(user.getUserId());
            } else {
                employerMenu.displayMenu(user.getUserId());
            }
        } catch (InvalidCredentialsException e) {
            System.out.println("Invalid email or password.");
            System.out.println("Please try again or use 'Forgot Password'.");

        } catch (BusinessException e) {
            System.out.println(e.getUserMessage());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            System.out.println("Something went wrong. Please try again.");
        }
    }

    private void handleForgotPassword() {
        System.out.print("Enter registered Email: ");
        String email = scanner.nextLine();
        System.out.print("Security Answer: ");
        String answer = scanner.nextLine();
        System.out.print("Enter New Password: ");
        String newPwd = scanner.nextLine();
        System.out.print("Confirm New Password: ");
        String confirmPwd = scanner.nextLine();

        if (authController.resetPassword(email, newPwd, confirmPwd)) {
            System.out.println("Password reset successful!");
        } else {
            System.out.println("Verification failed.");
        }
    }
}