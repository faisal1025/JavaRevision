package org.uber.location;

import org.uber.person.Driver;
import java.util.ArrayList;
import java.util.List;

public class Location {
    private final Long locationId;
    private Long address;
    List<Driver> drivers;
    public Location(Long locationId, Long address) {
        this.locationId = locationId;
        this.address = address;
        this.drivers = new ArrayList<>();
    }
    public Location(Long locationId, Long address, List<Driver> drivers) {
        this(locationId, address);
        this.drivers = drivers;
    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    public void setDrivers(List<Driver> drivers) {
        this.drivers = drivers;
    }

    public Long getAddress() {
        return address;
    }

    public void setAddress(Long address) {
        this.address = address;
    }

    public Long getLocationId() {
        return locationId;
    }

}
