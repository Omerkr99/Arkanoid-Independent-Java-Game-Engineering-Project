package Effects;

import Game.*;

public abstract class AnimationSprite implements Sprite {

    protected int framesLeft;

    public boolean isFinished() {
        return framesLeft <= 0;
    }

    /** פעולה שמתבצעת כשהאפקט מסתיים */
    public abstract void onFinish(GameLevel game);
}
