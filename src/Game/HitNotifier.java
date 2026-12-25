package Game;

import Game.HitListen;

public interface HitNotifier {
    // Add hl as a listener to hit events.
    void addHitListener(HitListen hl);
    // Remove hl from the list of listeners to hit events.

}