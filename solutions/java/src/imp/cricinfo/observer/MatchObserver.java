package imp.cricinfo.observer;

import imp.cricinfo.entity.Ball;
import imp.cricinfo.entity.Match;

public interface MatchObserver {
    void update(Match match, Ball lastBall);
}
