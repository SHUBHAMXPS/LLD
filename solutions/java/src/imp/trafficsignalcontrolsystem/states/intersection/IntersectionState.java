package imp.trafficsignalcontrolsystem.states.intersection;

import imp.trafficsignalcontrolsystem.IntersectionController;

public interface IntersectionState {
    void handle(IntersectionController context) throws InterruptedException;
}
