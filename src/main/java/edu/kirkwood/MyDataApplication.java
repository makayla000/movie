package edu.kirkwood;

import edu.kirkwood.dao.sql.SQLMovieDAO;
import edu.kirkwood.dao.sql.SQLVulnerabilityDAO;
import edu.kirkwood.model.sql.MovieEntity;
import edu.kirkwood.model.sql.VulnerabilityEntity;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

import static edu.kirkwood.view.UserInput.getInt;
import static edu.kirkwood.view.UserInput.getString;

@SpringBootApplication
public class MyDataApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyDataApplication.class, args);
    }

    @Bean
    CommandLineRunner run(SQLMovieDAO movieDAO,
                          SQLVulnerabilityDAO vulnerabilityDAO) {

        return args -> {
            boolean running = true;

            while (running) {
                System.out.println("\n===== Main Menu =====");
                System.out.println("1. Search Movies");
                System.out.println("2. Search Vulnerabilities");
                System.out.println("3. Quit");

                int choice = getInt("Choose an option", true, 1, 3);

                switch (choice) {
                    case 1:
                        String title = getString("Enter movie title");

                        List<MovieEntity> movies = movieDAO.search(title);

                        if (movies.isEmpty()) {
                            System.out.println(
                                    "No movies matching '" + title + "' were found."
                            );
                        } else {
                            movies.forEach(System.out::println);
                        }
                        break;

                    case 2:
                        String searchTerm = getString(
                                "Enter a CVE ID or affected product"
                        );

                        List<VulnerabilityEntity> vulnerabilities =
                                vulnerabilityDAO.search(searchTerm);

                        if (vulnerabilities.isEmpty()) {
                            System.out.println(
                                    "No vulnerabilities matching '" +
                                            searchTerm + "' were found."
                            );
                        } else {
                            vulnerabilities.forEach(System.out::println);
                        }
                        break;

                    default:
                        running = false;
                        System.out.println("Goodbye!");
                        break;
                }
            }
        };
    }
}