package com.proj.ticketing;

import java.time.LocalDate;
//import java.util.LocalDateTime;
import java.time.LocalDateTime;
import java.util.Map;

public class Event {
		private final String eventId;
		private final String name;
		private final LocalDateTime startTime;
		private final Map<String, Seat> seats;


		public Event(String eventId, String name, LocalDateTime startTime, Map<String, Seat> seats) {
				this.eventId = eventId;
				this.name = name;
				this.startTime = startTime;
				this.seats = seats;
		}

		public String getEventId() {
				return eventId;
		}

		public String getName() {
				return name;
		}

		public LocalDateTime getStartTime() {
				return startTime;
		}

		public Map<String, Seat> getSeats() {
				return seats;
		}

		@Override
		public String toString() {
				return "Event{" +
								"eventId='" + eventId + '\'' +
								", name='" + name + '\'' +
								", startTime=" + startTime +
								", seats=" + seats +
								'}';
		}


}
