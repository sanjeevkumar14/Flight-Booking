package com.example.FlightBooking.service;

import com.example.FlightBooking.entity.Flight;
import com.example.FlightBooking.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightService {
    @Autowired
    FlightRepository flightRepository;

    public List<Flight> getAllFlightsFromSourceToDestination(String source, String destination){
    return flightRepository.getAllFlightList().stream().filter(
            item -> item.getSource().equalsIgnoreCase(source) && item.getDestination().equalsIgnoreCase(destination)).collect(Collectors.toList());
    }
}
