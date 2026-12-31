package com.kodnest.placement;

import java.sql.SQLException;
import java.util.Scanner;

import com.kodnest.placement.dao.CandidateDAO;
import com.kodnest.placement.model.Candidate;

public class Main {

    public static void main(String[] args) {

        CandidateDAO dao = new CandidateDAO();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\nCANDIDATE MANAGEMENT");
            System.out.println("1. Register");
            System.out.println("2. View All");
            System.out.println("3. Search by ID");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("6. Exit");
            System.out.print("Choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {

                    case 1 -> {
                        int id = dao.insert(readCandidate(scanner, 0));
                        System.out.println("Registered Candidate ID: " + id);
                    }

                    case 2 ->
                        dao.findAll().forEach(System.out::println);

                    case 3 -> {
                        System.out.print("Candidate ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        Candidate c = dao.findById(id);

                        System.out.println(c == null ? "Not found" : c);
                    }

                    case 4 -> {
                        System.out.print("Candidate ID to update: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        boolean changed = dao.update(readCandidate(scanner, id));

                        System.out.println(changed ? "Updated" : "Not found");
                    }

                    case 5 -> {
                        System.out.print("Candidate ID to delete: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        boolean removed = dao.delete(id);

                        System.out.println(removed ? "Deleted" : "Not found");
                    }

                    case 6 -> {
                        return;
                    }

                    default ->
                        System.out.println("Invalid menu choice");
                }

            } catch (SQLException | IllegalArgumentException e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }
    }

    private static Candidate readCandidate(Scanner scanner, int id) {

        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Qualification: ");
        String qualification = scanner.nextLine().trim();

        System.out.print("CGPA (0-10): ");
        double cgpa = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Active backlogs: ");
        int backlogs = Integer.parseInt(scanner.nextLine().trim());

        if (name.isBlank() || email.isBlank()
                || qualification.isBlank() || !email.contains("@")
                || !Double.isFinite(cgpa) || cgpa < 0 || cgpa > 10
                || backlogs < 0) {

            throw new IllegalArgumentException("Invalid candidate details");
        }

        return new Candidate(id, name, email, qualification, cgpa, backlogs);
    }
}
