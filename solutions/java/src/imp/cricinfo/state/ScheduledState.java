package imp.cricinfo.state;

import imp.cricinfo.entity.Ball;
import imp.cricinfo.entity.Match;

public class ScheduledState implements MatchState {
    @Override
    public void processBall(Match match, Ball ball) {
        System.out.println("ERROR: Cannot process a ball for a match that has not started.");
    }
}
