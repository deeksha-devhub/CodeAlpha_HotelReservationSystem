# Hotel Reservation System

A console-based Java application for managing hotel room reservations, developed as part of the CodeAlpha Java Programming Internship.

## Overview
The system lets users browse and search rooms, make reservations with a simulated payment, and cancel bookings. Reservations are stored in a local file, so they remain available after the application restarts.

## Features
- Room categories: Standard, Deluxe and Suite
- Availability listing and category-based search
- Room booking with payment simulation
- Booking cancellation and booking details view
- File-based data persistence
- Validation of menu, room and night inputs

## Technical Details
- **Language:** Java
- **Concepts:** Encapsulation, Enums, Collections, File I/O, Exception Handling
- **Interface:** Command line

## Project Structure
```
src/
├── Main.java          # Menu and user input
├── Hotel.java         # Booking logic and file storage
├── Room.java          # Room details and category
└── Reservation.java   # Booking details and total amount
```

## Room Tariff
| Category | Rooms | Price per Night |
|---|---|---|
| Standard | 101, 102 | ₹1,500 |
| Deluxe | 201, 202 | ₹2,500 |
| Suite | 301, 302 | ₹4,000 |

## Getting Started
1. Clone the repository.
2. Open the project in IntelliJ IDEA and configure a JDK.
3. Mark `src` as the Sources Root, if required.
4. Run `Main.java`.

## Author
**Deeksha M M**
B.E. Computer Science and Engineering