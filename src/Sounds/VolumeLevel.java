package Sounds;

public enum VolumeLevel {
    MUTE,
    LOW,
    MEDIUM,
    HIGH;

    public VolumeLevel next() {
        return switch (this) {
            case MUTE -> LOW;
            case LOW -> MEDIUM;
            case MEDIUM -> HIGH;
            case HIGH -> MUTE;
        };
    }
}
