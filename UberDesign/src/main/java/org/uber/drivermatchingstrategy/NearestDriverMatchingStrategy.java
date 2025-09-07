package org.uber.drivermatchingstrategy;

import org.uber.location.Location;
import org.uber.person.Driver;

import java.util.List;

public class NearestDriverMatchingStrategy implements IDriverMatchingStrategy{
    @Override
    public Driver matchDriver(Location pickupLocation, List<Driver> availableDrivers) {
        // TODO: compute distance using pickupLocation.distanceTo(driverLocation)
        return availableDrivers.isEmpty() ? null : availableDrivers.get(0);
    }
}
