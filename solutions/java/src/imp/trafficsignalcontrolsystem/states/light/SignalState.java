package imp.trafficsignalcontrolsystem.states.light;

import imp.trafficsignalcontrolsystem.TrafficLight;

public interface SignalState {
    void handle(TrafficLight context);
}
