package edu.kirkwood.view;

import edu.kirkwood.dao.MovieDAO;
import edu.kirkwood.model.Movie;

import static edu.kirkwood.view.UIUtility.printMenu;
import static edu.kirkwood.view.UserInput.getInt;

public class MainMenu {

    /**
     * Displays the main menu and processes selections until the user quits.
     */
    public static void show() {
        String[] menuItems = {
                "Search Movies",
                "Search Vulnerabilities",
                "Quit"
        };

        while (true) {
            printMenu("Main Menu", menuItems);
            int choice = getInt("Choose an option", true, 1, menuItems.length);

            switch (choice) {
                case 1:
                    // Search movies
                    break;
                case 2:
                    // Search vulnerabilities
                    break;
                default:
                    return;
            }
        }
    }
}