package com.example.demo.model;

import java.time.LocalDateTime;
import java.util.*;

public class DemoAppDriver {
    public static void main(String[] args) {
        BookingManager manager = new BookingManager();
        Scanner scanner = new Scanner(System.in);

        // Sample users
        User user1 = new User("u1", "Alice", "alice@example.com");
        User user2 = new User("u2", "Bob", "bob@example.com");

        // Add sample rooms
        manager.addRoom(new ConferenceRoom("r1", "Room A", 10, Arrays.asList("Projector", "Whiteboard"), "1st Floor"));
        manager.addRoom(new ConferenceRoom("r2", "Room B", 5, Arrays.asList("TV"), "2nd Floor"));
        manager.addRoom(new ConferenceRoom("r3", "Room C", 20, Arrays.asList("Projector", "Video Conferencing"), "3rd Floor"));

        System.out.println("Welcome to Conference Room Booking App!");
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add conference room");
            System.out.println("2. View available rooms");
            System.out.println("3. Book a room");
            System.out.println("4. Cancel a booking");
            System.out.println("5. View my bookings");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 1) {
                System.out.print("Enter room ID: ");
                String roomId = scanner.nextLine();
                System.out.print("Enter room name: ");
                String name = scanner.nextLine();
                System.out.print("Enter capacity: ");
                int capacity = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Enter equipment (comma separated): ");
                String eq = scanner.nextLine();
                List<String> equipment = eq.isEmpty() ? new ArrayList<>() : Arrays.asList(eq.split(","));
                System.out.print("Enter location: ");
                String location = scanner.nextLine();
                manager.addRoom(new ConferenceRoom(roomId, name, capacity, equipment, location));
                System.out.println("Room added successfully.");
            } else if (choice == 2) {
                System.out.print("Enter start time (yyyy-MM-ddTHH:mm): ");
                LocalDateTime start = LocalDateTime.parse(scanner.nextLine());
                System.out.print("Enter end time (yyyy-MM-ddTHH:mm): ");
                LocalDateTime end = LocalDateTime.parse(scanner.nextLine());
                System.out.print("Minimum capacity required: ");
                int cap = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Required equipment (comma separated): ");
                String eq = scanner.nextLine();
                List<String> equipment = eq.isEmpty() ? new ArrayList<>() : Arrays.asList(eq.split(","));
                List<ConferenceRoom> available = manager.searchRooms(start, end, cap, equipment);
                if (available.isEmpty()) {
                    System.out.println("No rooms available for the given criteria.");
                } else {
                    System.out.println("Available rooms:");
                    for (ConferenceRoom room : available) {
                        System.out.println(room.getRoomId() + ": " + room.getName() + " (Capacity: " + room.getCapacity() + ", Equipment: " + room.getEquipment() + ", Location: " + room.getLocation() + ")");
                    }
                }
            } else if (choice == 3) {
                System.out.print("Enter your user ID (u1/u2): ");
                String uid = scanner.nextLine();
                User user = uid.equals("u1") ? user1 : user2;
                System.out.print("Enter room ID: ");
                String rid = scanner.nextLine();
                System.out.print("Enter start time (yyyy-MM-ddTHH:mm): ");
                LocalDateTime start = LocalDateTime.parse(scanner.nextLine());
                System.out.print("Enter end time (yyyy-MM-ddTHH:mm): ");
                LocalDateTime end = LocalDateTime.parse(scanner.nextLine());
                try {
                    Booking booking = manager.bookRoom(uid, user, rid, start, end);
                    System.out.println("Booking successful! Booking ID: " + booking.getBookingId());
                } catch (Exception e) {
                    System.out.println("Booking failed: " + e.getMessage());
                }
            } else if (choice == 4) {
                System.out.print("Enter your user ID (u1/u2): ");
                String uid = scanner.nextLine();
                System.out.print("Enter booking ID to cancel: ");
                String bid = scanner.nextLine();
                boolean result = manager.cancelBooking(bid, uid);
                if (result) {
                    System.out.println("Booking cancelled successfully.");
                } else {
                    System.out.println("Cancellation failed. Check booking ID and ownership.");
                }
            } else if (choice == 5) {
                System.out.print("Enter your user ID (u1/u2): ");
                String uid = scanner.nextLine();
                List<Booking> bookings = manager.getUserBookings(uid);
                if (bookings.isEmpty()) {
                    System.out.println("No active bookings.");
                } else {
                    for (Booking b : bookings) {
                        System.out.println("Booking ID: " + b.getBookingId() + ", Room: " + b.getRoom().getName() + ", Time: " + b.getTimeSlot().getStartTime() + " to " + b.getTimeSlot().getEndTime());
                    }
                }
            } else if (choice == 6) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}
