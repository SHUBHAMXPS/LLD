package imp.trafficsignalcontrolsystem.observer;

import imp.trafficsignalcontrolsystem.enums.Direction;
import imp.trafficsignalcontrolsystem.enums.LightColor;

public interface TrafficObserver {
    void update(int intersectionId, Direction direction, LightColor color);
}
