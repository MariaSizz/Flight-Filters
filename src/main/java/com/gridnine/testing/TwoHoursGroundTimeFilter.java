package com.gridnine.testing;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class TwoHoursGroundTimeFilter extends AbstractFlightFilter {
private static final long maxGroundTimeHours=2;
    public TwoHoursGroundTimeFilter() {
        super(flight ->
                calculateTotalGroundTime(flight));
    }

    private static boolean calculateTotalGroundTime(Flight flight){
        if(flight.getSegments().size() == 1){
            return true;
        }
        final List<Segment> segments = flight.getSegments();
        long totalGroundTime = 0;
        for (int i = 0; i < segments.size()-1; i++) {
            final LocalDateTime arrivalDate = segments.get(i).getArrivalDate();
            final LocalDateTime departureDate = segments.get(i + 1).getDepartureDate();
            final long groundTimeHours = Duration.between(arrivalDate, departureDate).toHours();
            totalGroundTime = totalGroundTime + groundTimeHours;
        }
        return totalGroundTime < maxGroundTimeHours;
    }
}
