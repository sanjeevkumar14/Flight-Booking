package com.example.FlightBooking.repository;

import com.example.FlightBooking.database.FlightList;
import com.example.FlightBooking.entity.Flight;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FlightRepository {

    @Autowired
    FlightList  flightList;

    public List<Flight> getAllFlightList(){
        return flightList.getAllFlights();
    }
}
