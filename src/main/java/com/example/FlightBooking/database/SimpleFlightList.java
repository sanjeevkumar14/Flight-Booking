package com.example.FlightBooking.database;

import com.example.FlightBooking.entity.Flight;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SimpleFlightList implements  FlightList {

    List<Flight> listOfFlights =  new ArrayList<>();

    public SimpleFlightList() {
        listOfFlights.add(new Flight("FL001", "Patna", "Delhi"));
        listOfFlights.add(new Flight("FL002", "Chandigarh" ,"Delhi"));
        listOfFlights.add(new Flight("FL003", "Patna" ,"Bangalore"));
        listOfFlights.add(new Flight("FL004", "Dubai" ," Mumbai"));
        listOfFlights.add(new Flight("FL005", "Patna" ,"Delhi"));
        listOfFlights.add(new Flight("FL0010", "Patna" ,"Lucknow"));
        listOfFlights.add(new Flight("FL006", "Patna" ,"Lucknow"));
        listOfFlights.add(new Flight("FL007", "Patna" ,"Lucknow"));
        listOfFlights.add(new Flight("FL009", "Chandigarh" ,"Lucknow"));
        listOfFlights.add(new Flight("FL008", "Patna" ,"Lucknow"));

    }

    @Override
    public List<Flight> getAllFlights(){
        return this.listOfFlights;
    }

}
