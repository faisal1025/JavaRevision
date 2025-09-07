package org.uber.ride;

import org.uber.drivermatchingstrategy.IDriverMatchingStrategy;
import org.uber.location.Location;
import org.uber.person.Driver;
import org.uber.person.Rider;
import org.uber.riderepository.IRideRepository;

public class RideService {
    private final IRideRepository rideRepository;
    private final IDriverMatchingStrategy driverMatchingStrategy;
    public RideService(IRideRepository rideRepository, IDriverMatchingStrategy driverMatchingStrategy) {
        this.rideRepository = rideRepository;
        this.driverMatchingStrategy = driverMatchingStrategy;
    }

    public Driver requestRide(Rider rider, Location pickup, Location drop) {
        Long rideId = rideRepository.generateRideId();
        Ride ride = new Ride(rideId, rider, pickup, drop);
        Driver available = driverMatchingStrategy.matchDriver(pickup, pickup.getDrivers());
        available.addRide(ride);
        rider.addRide(ride);
        rideRepository.save(ride);
        return available;
    }
}
