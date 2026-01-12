package com.proj.ticketing;
// TicketService.java
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.math.BigDecimal;

public class TicketService {
		private final Map<String, Event> events = new ConcurrentHashMap<>();
		private final PricingStrategy pricing;
		// seat holds to prevent race conditions
		private final Map<String, Long> heldSeatsExpiry = new ConcurrentHashMap<>();

		public TicketService(PricingStrategy pricing) { this.pricing = pricing; }

		public void addEvent(Event event) { events.put(event.getEventId(), event); }

		public List<Seat> listAvailableSeats(String eventId) {
				Event e = requireEvent(eventId);
				List<Seat> res = new ArrayList<>();
				for (Seat s : e.getSeats().values()) {
						if (s.getStatus() == SeatStatus.AVAILABLE) res.add(s);
				}
				return res;
		}

		public synchronized boolean holdSeat(String eventId, String seatId, long ttlMillis) {
				Event e = requireEvent(eventId);
				Seat s = requireSeat(e, seatId);
				if (s.getStatus() != SeatStatus.AVAILABLE) return false;
				s.setStatus(SeatStatus.HELD);
				heldSeatsExpiry.put(key(eventId, seatId), System.currentTimeMillis() + ttlMillis);
				return true;
		}
	  // synchronized let you  prevent race conditions like two threads booking at the same seat at the same time
		// it ensures that  check-then-update sequence (verify status, -> mark as booked, create ticket)
		public synchronized Optional<Ticket> bookSeat(String eventId, String seatId, Customer customer) {
				Event e = requireEvent(eventId);
				Seat s = requireSeat(e, seatId);
				// auto-release expired holds
				releaseIfExpired(eventId, seatId, s);
				if (s.getStatus() == SeatStatus.BOOKED) return Optional.empty();
				if (s.getStatus() == SeatStatus.AVAILABLE || s.getStatus() == SeatStatus.HELD) {
						s.setStatus(SeatStatus.BOOKED);
						BigDecimal price = pricing.priceFor(s);
						// immutable universally unique identifier UUID and generate a UUID
						Ticket t = new Ticket(UUID.randomUUID().toString(), eventId, seatId, price);
						// In real app: save ticket to repository, send email, generate QR
						return Optional.of(t);
				}
				return Optional.empty();
		}

		private void releaseIfExpired(String eventId, String seatId, Seat s) {
				String k = key(eventId, seatId);
				Long exp = heldSeatsExpiry.get(k);
				if (exp != null && System.currentTimeMillis() > exp && s.getStatus() == SeatStatus.HELD) {
						s.setStatus(SeatStatus.AVAILABLE);
						heldSeatsExpiry.remove(k);
				}
		}

		private Event requireEvent(String id) {
				Event e = events.get(id);
				if (e == null) throw new IllegalArgumentException("Event not found: " + id);
				return e;
		}
		private Seat requireSeat(Event e, String seatId) {
				Seat s = e.getSeats().get(seatId);
				if (s == null) throw new IllegalArgumentException("Seat not found: " + seatId);
				return s;
		}
		private String key(String eventId, String seatId) { return eventId + "|" + seatId; }
}
