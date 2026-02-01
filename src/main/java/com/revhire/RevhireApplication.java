package com.revhire;

import com.revhire.ui.MainMenu;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;
import java.util.Arrays;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@SpringBootApplication
public class RevhireApplication implements CommandLineRunner {

    @Autowired
    private MainMenu mainMenu;

    @Autowired
    private Environment env;
    private static final Logger logger = LogManager.getLogger(RevhireApplication.class);
    public static void main(String[] args) {

        SpringApplication.run(RevhireApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Check if the "test" profile is active
        boolean isTestProfile = Arrays.asList(env.getActiveProfiles()).contains("test");

        if (!isTestProfile) {
            mainMenu.displayMainMenu();
        } else {
            System.out.println("Test Profile Active: Skipping Console Menu Launch.");
        }
    }
}