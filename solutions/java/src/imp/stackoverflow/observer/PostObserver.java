package imp.stackoverflow.observer;

import imp.stackoverflow.entities.Event;

public interface PostObserver {
    void onPostEvent(Event event);
}
