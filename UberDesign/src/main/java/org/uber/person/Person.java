package org.uber.person;

import org.uber.ride.Ride;
import java.util.List;
import java.util.ArrayList;

public abstract class Person {
    private final Long userId;
    private String phoneNumber;
    private String name;
    protected List<Ride> rideList;

    protected Person(Long userId, String phoneNumber, String name) {
        this.userId = userId;
        this.phoneNumber = phoneNumber;
        this.name = name;
        this.rideList = new ArrayList<>();
    }

    protected Person(Long userId, String phoneNumber, String name, List<Ride> rideList) {
        this(userId, phoneNumber, name);
        this.rideList = rideList;
    }

    public List<Ride> getRideList() {
        return rideList;
    }

    public void setRideList(List<Ride> rideList) {
        this.rideList = rideList;
    }

    public abstract void addRide(Ride ride);

    public long getUserId() {
        return userId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
