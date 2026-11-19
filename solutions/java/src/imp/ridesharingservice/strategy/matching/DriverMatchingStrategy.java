package imp.ridesharingservice.strategy.matching;

import imp.ridesharingservice.entities.Driver;
import imp.ridesharingservice.entities.Location;
import imp.ridesharingservice.enums.RideType;

import java.util.List;

public interface DriverMatchingStrategy {
    List<Driver> findDrivers(List<Driver> allDrivers, Location pickupLocation, RideType rideType);
}
