# 🏢 Conference Room Booking System — Low Level Design (LLD)

## 📘 Table of Contents
- [Overview](#overview)
- [Key Classes](#key-classes)
- [Key Flows](#key-flows)
- [Class Diagram (UML)](#class-diagram-uml)
- [ER Diagram](#er-diagram)
- [Sequence Diagram: Book a Room](#sequence-diagram-book-a-room)
- [Image References](#image-references)

---

## 🧩 Overview
This document presents the **Low Level Design (LLD)** for the **Conference Room Booking System**.  
It defines class structure, relationships, and flow for room booking operations such as adding rooms, searching availability, and managing bookings.

---

## 🧠 Key Classes
| Class | Description |
|--------|--------------|
| **User** | Represents a system user with ID, name, and email. |
| **ConferenceRoom** | Represents a room with capacity, equipment, and location. |
| **Booking** | Represents a reservation for a room and timeslot. |
| **TimeSlot** | Represents booking duration (start and end time). |
| **BookingManager** | Handles bookings, room management, and user operations. |

---

## ⚙️ Key Flows
1. **Add Room** — Admin adds a new conference room.  
2. **Search Rooms** — User searches rooms by time, capacity, and equipment.  
3. **Book Room** — User books an available room for a specific timeslot.  
4. **Cancel Booking** — User cancels an existing booking.  
5. **View Bookings** — User views all active or past bookings.

---

## 🧱 Class Diagram (UML)
<img width="1059" height="1469" alt="Mermaid Chart - Create complex, visual diagrams with text -2025-11-06-063529" src="https://github.com/user-attachments/assets/57831560-1a3d-4567-936c-edefc751d463" />


---

## 🧮 ER Diagram
<img width="1313" height="2210" alt="Mermaid Chart - Create complex, visual diagrams with text -2025-11-06-063505" src="https://github.com/user-attachments/assets/ad0f46c3-bb02-4fb0-96af-db34bc41eaad" />

---

## 🔁 Sequence Diagram: Book a Room
<img width="2325" height="978" alt="Mermaid Chart - Create complex, visual diagrams with text -2025-11-06-063547" src="https://github.com/user-attachments/assets/d4fa326b-2645-4808-850b-13c54749755c" />

---

## 🖼️ Image References
| Diagram Type | Description |
|---------------|-------------|
| UML | Class-level structure and relationships |
| ER | Entity relationships and database schema |
| Sequence | Step-by-step booking process |
