package imp.onlineauctionsystem.observer;

import imp.onlineauctionsystem.entities.Auction;

public interface AuctionObserver {
    void onUpdate(Auction auction, String message);
}
