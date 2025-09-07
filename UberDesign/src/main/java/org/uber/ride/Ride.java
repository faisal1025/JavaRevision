package org.uber.ride;

import org.uber.person.Driver;
import org.uber.location.Location;
import org.uber.person.Rider;
import org.uber.person.Person;

public class Ride {
    private final Long rideId;
    private RideStatus rideStatus;
    private Rider rider;
    private Driver driver;
    private Location pickupLocation;
    private Location dropLocation;
    private Person cancelledBy;

    public Ride(long rideId, Rider rider, Location pickupLocation, Location dropLocation) {
        this.rideId = rideId;
        this.rider = rider;
        this.rideStatus = RideStatus.PENDING;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
    }
    public Ride(long rideId, RideStatus ridestatus, Rider rider, Location pickupLocation, Location dropLocation){
        this(rideId, rider, pickupLocation, dropLocation);
        this.rideStatus = ridestatus;
    }

    public void setCancelledBy(Person cancelledBy) {
        this.cancelledBy = cancelledBy;
    }

    public Person getCancelledBy() {
        return cancelledBy;
    }

    public RideStatus getRideStatus() {
        return rideStatus;
    }

    public void setRideStatus(RideStatus rideStatus) {
        this.rideStatus = rideStatus;
    }

    public Long getRideId() {
        return rideId;
    }

    public Rider getRider() {
        return rider;
    }

    public void setRider(Rider rider) {
        this.rider = rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Location getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(Location pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public Location getDropLocation() {
        return dropLocation;
    }

    public void setDropLocation(Location dropLocation) {
        this.dropLocation = dropLocation;
    }
}
