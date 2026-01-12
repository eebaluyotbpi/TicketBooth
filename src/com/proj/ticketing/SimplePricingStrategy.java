package com.proj.ticketing;

import java.math.BigDecimal;

public class SimplePricingStrategy implements PricingStrategy{

		@Override//// Override
		public BigDecimal priceFor(Seat seat) {
				return seat.getType() == SeatType.VIP ? BigDecimal.valueOf(25.00)
								: BigDecimal.valueOf(12.00);
		}

}
