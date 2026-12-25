package Sounds;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import java.io.BufferedInputStream;
import java.io.InputStream;

import java.util.HashMap;
import java.util.Map;


public class SoundLoader {

    private static final Map<String, Clip> clips = new HashMap<>();

    public static void loadAllSounds() {
        load(Sounds.BALL_BOUNCE);
        load(Sounds.BLIP);
        load(Sounds.BRICK_BREAK);
        load(Sounds.EXPLOSION);
        load(Sounds.FREEZE);
        load(Sounds.LASER_SHOT);
        load(Sounds.LIFE_LOST);
        load(Sounds.POWERUP);
        load(Sounds.POWERUP_COLLECT);
        load(Sounds.SLOWMOTION);
        load(Sounds.SILENCE);
        load(Sounds.UNBREAKABLE_CLINK);
        load(Sounds.WALL_HIT);
        load(Sounds.POWERUPLASER);
        load(Sounds.POWERUP_Collected);
        load(Sounds.Fire);
        load(Sounds.Burned);
        load(Sounds.Laser_Hit);
        load(Sounds.Boss_Death);
        load(Sounds.BossBeamCharge);
        load(Sounds.BossBeamFire);
        load(Sounds.POWERUP_LASER);
        load(Sounds.LASER_HIT);
        load(Sounds.BOSS_BEAM_CHARGE);
        load(Sounds.BOSS_BEAM_FIRE);
        load(Sounds.BOSS_DEATH);
        load(Sounds.HEARTBEAT_NORMAL);
        load(Sounds.HEARTBEAT_FAST);
        load(Sounds.HEARTBEAT_PANIC);
        load(Sounds.Count);
        load(Sounds.GO);
        load(Sounds.TYPE_HARD);
        load(Sounds.TYPE_SOFT);
        load(Sounds.BACKSPACE_HARD);
        load(Sounds.BACKSPACE_SOFT);
        load(Sounds.ENTER_HARD);
        load(Sounds.ENTER_SOFT);

        System.out.println("Loaded " + clips.size() + " sound files.");
    }

    private static void load(String path) {
        try {
            InputStream is = SoundLoader.class.getClassLoader().getResourceAsStream(path);
            if (is == null) {
                System.out.println("❌ Not found: " + path);
                return;
            }

            AudioInputStream ais = AudioSystem.getAudioInputStream(new BufferedInputStream(is)); // נדרש mark/reset, שחסר בקריאה מ-jar
            Clip clip = AudioSystem.getClip();
            clip.open(ais);

            clips.put(path, clip);
            System.out.println("Loaded: " + path);

        } catch (Exception e) {
            System.out.println("❌ Error loading " + path + ": " + e.getMessage());
        }
    }

    public static void play(String name) {
        Clip c = clips.get(name);
        if (c == null) return;

        try {
            if (c.isRunning()) c.stop();
            c.setFramePosition(0);
            FloatControl gain = (FloatControl) c.getControl(FloatControl.Type.MASTER_GAIN);
            float baseDb = SoundSystem.getDbValue();

            // =========================
            // 2️⃣ attenuation פר־סאונד
            // =========================
            float attenuation = getSoundAttenuation(name);

            // הגנה: לא לאפס לגמרי (log10)
            attenuation = Math.max(attenuation, 0.01f);

            // =========================
            // 3️⃣ חישוב dB סופי
            // =========================
            float finalDb = baseDb + (float)(20.0 * Math.log10(attenuation));

            // clamp לטווח החוקי של הקליפ
            finalDb = Math.max(gain.getMinimum(),
                    Math.min(gain.getMaximum(), finalDb));

            gain.setValue(finalDb);
            c.start();

        } catch (Exception e) {
            System.out.println("Volume control failed: " + e.getMessage());
            c.start();
        }
    }

    public static void loop(String name) {
        Clip c = clips.get(name);
        if (c == null) return;

        try {
            if (c.isRunning()) {
                return; // כבר בלופ, לא מתחילים מחדש
            }

            c.setFramePosition(0);

            // החלת ווליום מתוך SoundSystem
            FloatControl gain = (FloatControl) c.getControl(FloatControl.Type.MASTER_GAIN);
            gain.setValue(SoundSystem.getDbValue());

            c.loop(Clip.LOOP_CONTINUOUSLY);

        } catch (Exception e) {
            System.out.println("Loop failed: " + e.getMessage());
            c.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }
    public static void stop(String name) {
        Clip c = clips.get(name);
        if (c == null) return;

        try {
            if (c.isRunning()) {
                c.stop();
                c.setFramePosition(0); // מוכן לפעם הבאה
            }
        } catch (Exception e) {
            System.out.println("Stop failed: " + e.getMessage());
        }
    }
    private static float getSoundAttenuation(String name) {
        return switch (name) {

            // =========================
            // UI – typing sounds
            // =========================
            case Sounds.TYPE_HARD,
                    Sounds.TYPE_SOFT -> 0.35f;

            case Sounds.BACKSPACE_HARD,
                    Sounds.BACKSPACE_SOFT -> 0.45f;

            case Sounds.ENTER_HARD,
                    Sounds.ENTER_SOFT -> 0.6f;

            // =========================
            // default
            // =========================
            default -> 1.0f;
        };
    }



}
