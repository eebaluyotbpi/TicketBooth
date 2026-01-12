package com.proj.ticketing;
import java.math.BigDecimal;



public class Ticket {

		private final String ticketId;
		private final String eventId;
		private final String seatId;
		private final BigDecimal price;


		public Ticket(String ticketId, String eventId, String seatId, BigDecimal price) {
				this.ticketId = ticketId;
				this.eventId = eventId;
				this.seatId = seatId;
				this.price = price;
		}

		public String getTicketId() {
				return ticketId;
		}

		public String getEventId() {
				return eventId;
		}

		public String getSeatId() {
				return seatId;
		}

		public BigDecimal getPrice() {
				return price;
		}
}
