package com.gridnine.testing;

import java.time.LocalDateTime;

public class DepartureInPastFilter extends AbstractFlightFilter{

    public DepartureInPastFilter() {
        super(flight -> {
            final LocalDateTime departureDate = flight.getSegments().get(0).getDepartureDate();
            return departureDate.isAfter(LocalDateTime.now());
        });
    }


}
