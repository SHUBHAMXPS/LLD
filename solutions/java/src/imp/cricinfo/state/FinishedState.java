package imp.cricinfo.state;

import imp.cricinfo.entity.Ball;
import imp.cricinfo.entity.Match;

public class FinishedState implements MatchState {
    @Override
    public void processBall(Match match, Ball ball) {
        System.out.println("ERROR: Cannot process a ball for a finished match.");
    }
}
