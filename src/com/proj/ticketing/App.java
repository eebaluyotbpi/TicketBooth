package com.proj.ticketing;
// App.java
import java.time.LocalDateTime;
import java.util.*;
public class App {
		public static void main(String[] args) {
				// Build a sample event with seats
				Map<String, Seat> seats = new LinkedHashMap<>();
				for (int i = 1; i <= 15; i++) {
						String id = "A" + i;
						seats.put(id, new Seat(id, i <= 5 ? SeatType.VIP : SeatType.REGULAR));
				}
				Event event = new Event("EVT-001", "Friday Night Show", LocalDateTime.now().plusDays(1), seats);

				TicketService service = new TicketService(new SimplePricingStrategy());
				service.addEvent(event);

				Scanner sc = new Scanner(System.in);
				System.out.println("=== Ticket Booth ===");
				while (true) {
						System.out.println("\n1) List available seats\n2) Hold a seat\n3) Book a seat\n4) Exit");
						System.out.print("Choose: ");
						int choice = Integer.parseInt(sc.nextLine().trim());

						try {
								if (choice == 1) {
										List<Seat> avail = service.listAvailableSeats("EVT-001");
										System.out.println("Available seats:");
										for (Seat s : avail) System.out.println("- " + s.getId() + " (" + s.getType() + ")");
								} else if (choice == 2) {
										System.out.print("Seat ID to hold: ");
										String seatId = sc.nextLine().trim();
										boolean ok = service.holdSeat("EVT-001", seatId, 60_000); // 1 minute hold
										System.out.println(ok ? "Seat held." : "Unable to hold (not available).");
								} else if (choice == 3) {
										System.out.print("Seat ID to book: ");
										String seatId = sc.nextLine().trim();
										System.out.print("Customer name: ");
										String name = sc.nextLine().trim();
										System.out.print("Customer email: ");
										String email = sc.nextLine().trim();
										Optional<Ticket> ticket = service.bookSeat("EVT-001", seatId, new Customer(name, email));
										if (ticket.isPresent()) {
												Ticket t = ticket.get();
												System.out.printf("Booked! Ticket #%s seat %s price %s%n",
																t.getTicketId(), t.getSeatId(), t.getPrice());
										} else {
												System.out.println("Booking failed (seat unavailable).");
										}
								} else if (choice == 4) {
										System.out.println("Goodbye!");
										break;
								} else {
										System.out.println("Invalid choice.");
								}
						} catch (Exception ex) {
								System.out.println("Error: " + ex.getMessage());
						}
				}
		}
}
