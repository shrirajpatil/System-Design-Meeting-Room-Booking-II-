package com.example.demo.model;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class BookingManager {
    private Map<String, ConferenceRoom> rooms = new HashMap<>();
    private Map<String, Booking> bookings = new HashMap<>();
    private Map<String, List<Booking>> userBookings = new HashMap<>();

    public void addRoom(ConferenceRoom room) {
        rooms.put(room.getRoomId(), room);
    }

    public List<ConferenceRoom> searchRooms(LocalDateTime start, LocalDateTime end, int minCapacity, List<String> requiredEquipment) {
        List<ConferenceRoom> availableRooms = new ArrayList<>();
        for (ConferenceRoom room : rooms.values()) {
            if (room.getCapacity() < minCapacity) continue;
            if (!room.getEquipment().containsAll(requiredEquipment)) continue;
            boolean isAvailable = true;
            for (Booking booking : room.getBookings()) {
                if (booking.getStatus() == Booking.Status.ACTIVE && booking.getTimeSlot().overlaps(new TimeSlot(start, end))) {
                    isAvailable = false;
                    break;
                }
            }
            if (isAvailable) availableRooms.add(room);
        }
        return availableRooms;
    }

    public Booking bookRoom(String userId, User user, String roomId, LocalDateTime start, LocalDateTime end) {
        ConferenceRoom room = rooms.get(roomId);
        if (room == null) throw new IllegalArgumentException("Invalid room ID");
        if (start.isBefore(LocalDateTime.now())) throw new IllegalArgumentException("Cannot book past time slot");
        for (Booking booking : room.getBookings()) {
            if (booking.getStatus() == Booking.Status.ACTIVE && booking.getTimeSlot().overlaps(new TimeSlot(start, end))) {
                throw new IllegalArgumentException("Room already booked for this time slot");
            }
        }
        String bookingId = UUID.randomUUID().toString();
        Booking booking = new Booking(bookingId, user, room, new TimeSlot(start, end));
        room.addBooking(booking);
        bookings.put(bookingId, booking);
        userBookings.computeIfAbsent(userId, k -> new ArrayList<>()).add(booking);
        return booking;
    }

    public boolean cancelBooking(String bookingId, String userId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null || !booking.getUser().getUserId().equals(userId)) {
            return false;
        }
        if (booking.getStatus() == Booking.Status.CANCELLED) {
            return false;
        }
        booking.cancel();
        booking.getRoom().removeBooking(booking);
        return true;
    }

    public List<Booking> getUserBookings(String userId) {
        return userBookings.getOrDefault(userId, Collections.emptyList())
                .stream().filter(b -> b.getStatus() == Booking.Status.ACTIVE)
                .collect(Collectors.toList());
    }

    public Map<String, ConferenceRoom> getRooms() {
        return rooms;
    }
}

