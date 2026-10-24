package org.example;

import org.example.dao.DatabaseInitializer;
import org.example.dao.UserDao;
import org.example.ui.MenuUi;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize Database & verify SQLite PRAGMA Foreign Keys
        DatabaseInitializer.initializeDatabase();

        // 2. Instantiate DAOs & shared utilities
        UserDao userDao = new UserDao();
        Scanner scanner = new Scanner(System.in);

        // 3. Delegate execution flow to MenuUi handler
        MenuUi menuUi = new MenuUi(userDao, scanner);
        menuUi.start();

        scanner.close();
    }
}