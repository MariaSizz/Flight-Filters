package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    private static List<Flight> listToFilter;
        public static void main(String[] args) {
        listToFilter = FlightBuilder.createFlights();
        printFlights(listToFilter);
        System.out.println("Проверка на прибытие после вылета.");
        ArrivalBeforeDepartureFilter arrivalBeforeDepartureFilter = new ArrivalBeforeDepartureFilter();
        listToFilter = arrivalBeforeDepartureFilter.filter(listToFilter);
        printFlights(listToFilter);

        System.out.println("Проверка на следующий вылет после 2х часов на земле.");
        TwoHoursGroundTimeFilter twoHoursGroundTimeFilter = new TwoHoursGroundTimeFilter();
        listToFilter = twoHoursGroundTimeFilter.filter(listToFilter);
        printFlights(listToFilter);

        System.out.println("Проверка на вылет в прошлом.");
        DepartureInPastFilter departureInPastFilter = new DepartureInPastFilter();
        listToFilter = departureInPastFilter.filter(listToFilter);
        printFlights(listToFilter);

    }
    private static void printFlights(List<Flight> flights) {
        if (flights.isEmpty()) {
            System.out.println("Нет перелетов");
            return;
        }
        for (int i = 0; i < flights.size(); i++) {
            System.out.println(flights.get(i).toString());
        }
    }

    }