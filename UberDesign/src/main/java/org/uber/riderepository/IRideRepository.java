package org.uber.riderepository;

import org.uber.ride.Ride;

public interface IRideRepository {
    Ride save(Ride ride);
    Ride findById(Long rideId);
    Long generateRideId();
}
