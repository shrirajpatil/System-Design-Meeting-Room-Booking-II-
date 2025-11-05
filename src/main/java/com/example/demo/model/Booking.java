package com.example.demo.model;

public class Booking {
    public enum Status { ACTIVE, CANCELLED }

    private String bookingId;
    private User user;
    private ConferenceRoom room;
    private TimeSlot timeSlot;
    private Status status;

    public Booking(String bookingId, User user, ConferenceRoom room, TimeSlot timeSlot) {
        this.bookingId = bookingId;
        this.user = user;
        this.room = room;
        this.timeSlot = timeSlot;
        this.status = Status.ACTIVE;
    }

    public String getBookingId() {
        return bookingId;
    }

    public User getUser() {
        return user;
    }

    public ConferenceRoom getRoom() {
        return room;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public Status getStatus() {
        return status;
    }

    public void cancel() {
        this.status = Status.CANCELLED;
    }
}

