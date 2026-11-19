package imp.ridesharingservice.observer;

import imp.ridesharingservice.entities.Trip;

public interface TripObserver {
    void onUpdate(Trip trip);
}
