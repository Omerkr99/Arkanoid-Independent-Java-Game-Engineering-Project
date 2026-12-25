package Blocks;

public enum BlockType {
    NORMAL(1),
    SLOW(4),
    UNBREAKABLE(2),
    BONUS(3),
    EXPLODING(5),
    DEATH(6);

    private final int id;

    BlockType(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    // המרה ממספר לטייפ
    public static BlockType fromInt(int type) {
        if (type == 7) return NORMAL; // ✅ תיקון זמני כדי לא לקרוס
        for (BlockType t : values()) {
            if (t.id == type) return t;
        }
        throw new IllegalArgumentException("Unknown block type: " + type);
    }
}