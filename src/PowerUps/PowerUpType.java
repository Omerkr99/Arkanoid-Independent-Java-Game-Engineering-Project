package PowerUps;

public enum PowerUpType {

    EXPAND_PADDLE(1),
    SHRINK_PADDLE(2),
    FASTBALL(8),
    LASER(3),
    MULTIBALL(4),
    SLOW_MOTION(5),
    EXTRA_LIFE(6),
    SHIELD(9),
    FIREBALL(7);

    private final int id;

    PowerUpType(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public static PowerUpType fromId(int id) {
        for (PowerUpType type : values()) {
            if (type.id == id) return type;
        }
        return null;
    }
}
