package com.ankit.TravelApplicationRunner;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ankit.TravelController.TravelController;
import com.ankit.entity.Travel;

@Component
public class TravelApplicationRunner implements CommandLineRunner {

	@Autowired
    private TravelController controller;
	
	@Override
	public void run(String... args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Travel Booking System =====");
            System.out.println("1. Add a new travel booking");
            System.out.println("2. Retrieve all travel bookings");
            System.out.println("3. Find a travel booking by ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            Travel travel = new Travel();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    Long id = sc.nextLong();
                    sc.nextLine();

                    System.out.print("Enter Destination: ");
                    String destination = sc.nextLine();
                    
                    System.out.println("Enter TransportationMode: ");
                    String transportationMode = sc.nextLine();
                    

                    System.out.print("Enter Price: ");
                    Double price = sc.nextDouble();
                    travel.setId(id);
                    travel.setDestination(destination);
                    travel.setTransportationMode(transportationMode);
                    travel.setPrice(price);

                    controller.addTravel(travel);
                    break;

                case 2:
                    controller.retrieveAllTravels();
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    Long searchId = sc.nextLong();
                    controller.findTravelById(searchId);
                    break;

                case 4:
                    System.out.println("Exiting application...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

}
