package com.proj.ticketing;

import java.math.BigDecimal;

public interface PricingStrategy {
		BigDecimal priceFor(Seat seat);


}
