package org.uber.person;
// packages (namespaces) are very useful for separating the codebase it increases
// cleanness code

import java.util.List;
import org.uber.ride.Ride;

public class Rider extends Person {
    public Rider(Long userId, String phoneNumber, String name) {
        super(userId, phoneNumber, name);
    }
    public Rider(Long userId, String phoneNumber, String name, List<Ride> rideList) {
        super(userId, phoneNumber, name, rideList);
    }

    @Override
    public void addRide(Ride ride) {
        this.rideList.add(ride);
    }
}
