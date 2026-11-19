package imp.ridesharingservice.strategy.pricing;

import imp.ridesharingservice.entities.Location;
import imp.ridesharingservice.enums.RideType;

public interface PricingStrategy {
    double calculateFare(Location pickup, Location dropoff, RideType rideType);
}
