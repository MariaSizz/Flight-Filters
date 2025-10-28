package com.gridnine.testing;

public class ArrivalBeforeDepartureFilter extends AbstractFlightFilter{

    public ArrivalBeforeDepartureFilter() {
        super(flight ->
           flight.getSegments().stream().allMatch(segment ->
                   segment.getArrivalDate().isAfter(segment.getDepartureDate()))
        );
    }
}
