package org.uber.riderepository;

import org.uber.ride.Ride;
import java.util.HashMap;

public class InMemoryRideRepository implements IRideRepository {
    private static Long rideId = 1001L;
    private static final HashMap<Long, Ride> rideRecord = new HashMap<>();
    @Override
    public Ride save(Ride ride) {
        rideRecord.put(ride.getRideId(), ride);
        return ride;
    }

    @Override
    public Ride findById(Long rideId) {
        return rideRecord.get(rideId);
    }

    @Override
    public synchronized Long generateRideId(){
        return ++rideId;
    }
}
