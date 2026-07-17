package main;

import model.Location;
import model.NavigationGraph;
import algorithm.DijkstraRouter;
import java.util.List;
import java.util.Scanner;

public class SmartRouteApp {
    public static void main(String[] args) {
        NavigationGraph cityMap = new NavigationGraph();

        cityMap.addLocation("A", "Agra Portal Gate");
        cityMap.addLocation("B", "Mathura Hub");
        cityMap.addLocation("C", "GLA Campus Gate");
        cityMap.addLocation("D", "Sanjay Place Agra");
        cityMap.addLocation("E", "Agra Fort Station");

        cityMap.addRoad("A", "B", 45.0);
        cityMap.addRoad("B", "C", 12.0);
        cityMap.addRoad("A", "D", 8.0);
        cityMap.addRoad("D", "E", 4.0);
        cityMap.addRoad("E", "C", 52.0);

        Scanner scanner = new Scanner(System.in);
        System.out.println("=========================================================");
        System.out.println(" Welcome to SmartRoute - GPS Navigation Engine (Java/DSA) ");
        System.out.println("=========================================================");

        while (true) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Find Shortest Path (Baseline)");
            System.out.println("2. Update Real-Time Traffic Conditions");
            System.out.println("3. Find Shortest Path (Live Traffic Adjusted)");
            System.out.println("4. Exit");
            System.out.print("> ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please select a valid number.");
                continue;
            }

            if (choice == 4) {
                System.out.println("Exiting SmartRoute Engine. Safe travels!");
                break;
            }

            switch (choice) {
                case 1:
                case 3:
                    System.out.println("\nRegistered Locations:");
                    for (Location loc : cityMap.getAllLocations()) {
                        System.out.println("- [" + loc.getId() + "] " + loc.getName());
                    }

                    System.out.print("\nEnter Source Location ID: ");
                    String startId = scanner.nextLine().trim().toUpperCase();
                    System.out.print("Enter Destination Location ID: ");
                    String endId = scanner.nextLine().trim().toUpperCase();

                    Location start = cityMap.getLocation(startId);
                    Location end = cityMap.getLocation(endId);

                    if (start == null || end == null) {
                        System.out.println("Error: Invalid location IDs selected.");
                        break;
                    }

                    List<Location> route = DijkstraRouter.findShortestPath(cityMap, start, end);
                    double cost = DijkstraRouter.calculatePathCost(cityMap, route);

                    if (route.isEmpty()) {
                        System.out.println("No connected routes found between " + start.getName() + " and " + end.getName());
                    } else {
                        System.out.println("\nOPTIMAL ROUTE DISCOVERED:");
                        for (int i = 0; i < route.size(); i++) {
                            System.out.print(route.get(i).getName());
                            if (i < route.size() - 1) System.out.print(" -> ");
                        }
                        System.out.printf("\nTotal Dynamic Cost: %.2f%n", cost);
                    }
                    break;

                case 2:
                    System.out.println("\nEnter the Road endpoint IDs to simulate congestion:");
                    System.out.print("Endpoint A ID: ");
                    String roadSrc = scanner.nextLine().trim().toUpperCase();
                    System.out.print("Endpoint B ID: ");
                    String roadDest = scanner.nextLine().trim().toUpperCase();
                    System.out.print("Enter Traffic Factor (1.0 clear -> 5.0 heavy gridlock): ");
                    
                    double factor;
                    try {
                        factor = Double.parseDouble(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid traffic factor format.");
                        break;
                    }

                    boolean success = cityMap.updateTraffic(roadSrc, roadDest, factor);
                    if (success) {
                        System.out.printf("Success: Road traffic updated to %.1fx%n", factor);
                    } else {
                        System.out.println("Error: Road connection not found.");
                    }
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}
