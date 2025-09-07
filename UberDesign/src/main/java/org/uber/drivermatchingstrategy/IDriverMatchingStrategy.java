package org.uber.drivermatchingstrategy;

import org.uber.location.Location;
import org.uber.person.Driver;

import java.util.List;

public interface IDriverMatchingStrategy {
    Driver matchDriver(Location pickupLocation, List<Driver> availableDrivers);
}
