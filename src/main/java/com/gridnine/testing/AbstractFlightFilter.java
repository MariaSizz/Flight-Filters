package com.gridnine.testing;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public abstract class AbstractFlightFilter implements FlightFilter {
protected final Predicate<Flight> predicate;

    public AbstractFlightFilter(Predicate<Flight> predicate) {
        this.predicate = predicate;
    }

    @Override
    public List<Flight> filter(List<Flight> flights) {
        return flights.stream().filter(predicate).collect(Collectors.toList());
    }
}
