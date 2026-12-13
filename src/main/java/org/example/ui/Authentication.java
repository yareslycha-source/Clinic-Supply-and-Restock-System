package org.example.ui;

import org.example.dao.UserDao;
import org.example.model.User;
import java.util.Scanner;

// Handles login for all roles and sends each user to the correct menu
public class Authentication {
    private final UserDao userDao;
    private final Scanner scanner;

    public Authentication(UserDao userDao, Scanner scanner) {
        this.userDao = userDao;
        this.scanner = scanner;
    }

    public void login() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = userDao.getUserByUsername(username);
        if (user == null || !user.getPassword().equals(password)) {
            System.out.println("Invalid username or password.");
            return;
        }

        if ("PENDING".equalsIgnoreCase(user.getStatus())) {
            System.out.println("Your account is currently PENDING approval by an administrator.");
            return;
        }

        if ("REJECTED".equalsIgnoreCase(user.getStatus())) {
            System.out.println("Your account has been REJECTED.");
            return;
        }

        System.out.println("Login successful! Welcome, " + user.getUsername() + " [" + user.getRole() + "]");
        routeUserMenu(user);
    }

    private void routeUserMenu(User user) {
        if ("ADMIN".equalsIgnoreCase(user.getRole())) {
            AdminMenu adminMenu = new AdminMenu(userDao, scanner);
            adminMenu.showMenu();
        } else {
            System.out.println("[Redirecting to " + user.getRole() + " dashboard... Press Enter to logout]");
            scanner.nextLine();
        }
    }
}