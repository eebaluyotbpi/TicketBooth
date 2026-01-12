package com.proj.ticketing;

public class Seat {
		private final String id; // e.g A10
		private final SeatType type;
		private SeatStatus status;

		public Seat(String id, SeatType type) {
				this.id = id; this.type = type; this.status = SeatStatus.AVAILABLE;
		}


		// Setter Getters
		public String getId() {
				return id;
		}

		public SeatType getType() {
				return type;
		}

		public SeatStatus getStatus() {
				return status;
		}

		public void setStatus(SeatStatus status) {
				this.status = status;
		}


		@Override
		public String toString() {
				return "Seat{" +
								"id='" + id + '\'' +
								", type=" + type +
								", status=" + status +
								'}';
		}
}
