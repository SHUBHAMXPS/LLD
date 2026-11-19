package imp.onlineshoppingservice.observer;

import imp.onlineshoppingservice.models.Order;

public interface OrderObserver {
    void update(Order order);
}
