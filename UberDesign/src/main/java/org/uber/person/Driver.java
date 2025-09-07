package org.uber.person;

import org.uber.ride.Ride;

import java.util.List;

public class Driver extends Person {
    public Driver(Long userId, String phoneNumber, String name) {
        super(userId, phoneNumber, name);
    }
    public Driver(Long userId, String phoneNumber, String name, List<Ride> rideList) {
        super(userId, phoneNumber, name, rideList);
    }

    @Override
    public void addRide(Ride ride) {
        this.rideList.add(ride);
    }
}
