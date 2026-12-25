package Levels;

import Blocks.BlockDropConfig;
import PowerUps.PowerUpType;
import Game.Velocity;
import Backround.SpaceBackground;

import java.io.BufferedReader;
import java.io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LevelSpecificationReader {

    public List<LevelInformation> fromReader(Reader reader) {
        List<LevelInformation> levels = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(reader)) {

            String line;
            LevelData data = null;

            boolean readingBlocks = false;
            boolean readingPowerups = false;
            List<int[]> blockRows = new ArrayList<>();

            while ((line = br.readLine()) != null) {
                line = line.trim();

                // ---------------------------------
                // Skip empty / comments
                // ---------------------------------
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                // ---------------------------------
                // Start new level
                // ---------------------------------
                if (line.startsWith("level_name:")) {

                    // סגירת שלב קודם
                    if (data != null) {
                        data.template = blockRows.toArray(new int[0][]);
                        levels.add(new FileLevel(data));
                    }

                    data = new LevelData();
                    blockRows.clear();
                    data.dropConfig = new BlockDropConfig();
                    data.isBoss = false;        // ברירת מחדל
                    data.bossType = null;

                    data.name = value(line);
                    data.velocities = new ArrayList<>();
                    data.balls = 0;
                    continue;
                }

                if (data == null) {
                    continue;
                }

                // ---------------------------------
                // Sections
                // ---------------------------------
                if (line.equals("blocks_start")) {
                    readingBlocks = true;
                    continue;
                }

                if (line.equals("blocks_end")) {
                    readingBlocks = false;
                    continue;
                }

                if (line.equals("powerups_start")) {
                    readingPowerups = true;
                    continue;
                }

                if (line.equals("powerups_end")) {
                    readingPowerups = false;
                    continue;
                }

                // ---------------------------------
                // Blocks matrix (normal levels only)
                // ---------------------------------
                if (readingBlocks) {
                    String[] parts = line.split("\\s+");
                    int[] row = new int[parts.length];
                    for (int i = 0; i < parts.length; i++) {
                        row[i] = Integer.parseInt(parts[i]);
                    }
                    blockRows.add(row);
                    continue;
                }

                // ---------------------------------
                // Powerups
                // ---------------------------------
                if (readingPowerups) {
                    String[] parts = line.split("\\s+");
                    int blockType = Integer.parseInt(parts[0].split("=")[1]);
                    PowerUpType type = PowerUpType.valueOf(parts[1]);
                    double rate = Double.parseDouble(parts[2]);
                    data.dropConfig.setDropRate(blockType, type, rate);
                    continue;
                }

                // ---------------------------------
                // Key : Value parsing
                // ---------------------------------
                if (line.startsWith("level_type:")) {
                    data.isBoss = value(line).equalsIgnoreCase("boss");

                } else if (line.startsWith("boss:")) {
                    data.bossType = value(line);

                } else if (line.startsWith("level_objective:")) {
                    data.objective = value(line);

                } else if (line.startsWith("block_width:")) {
                    data.blockWidth = intValue(line);

                } else if (line.startsWith("block_height:")) {
                    data.blockHeight = intValue(line);

                } else if (line.startsWith("start_x:")) {
                    data.startX = intValue(line);

                } else if (line.startsWith("start_y:")) {
                    data.startY = intValue(line);

                } else if (line.startsWith("vertical_gap:")) {
                    data.verticalGap = intValue(line);

                } else if (line.startsWith("balls:")) {
                    data.balls = intValue(line);

                } else if (line.startsWith("paddle_speed:")) {
                    data.paddleSpeed = intValue(line);

                } else if (line.startsWith("paddle_width:")) {
                    data.paddleWidth = intValue(line);

                } else if (line.startsWith("background:")) {
                    // כרגע רק Space
                    data.background = new SpaceBackground();

                }
                else if (line.startsWith("boss_size:")) {
                    data.bossSize = intValue(line);

                } else if (line.startsWith("boss_y:")) {
                    data.bossY = intValue(line);

                } else if (line.startsWith("boss_min_x:")) {
                    data.bossMinX = Double.parseDouble(value(line));

                } else if (line.startsWith("boss_max_x:")) {
                    data.bossMaxX = Double.parseDouble(value(line));
                }
                else if (line.startsWith("ball_velocity:")) {
                    // angle=300 speed=4.5
                    String[] parts = value(line).split("\\s+");
                    double angle = Double.parseDouble(parts[0].split("=")[1]);
                    double speed = Double.parseDouble(parts[1].split("=")[1]);
                    List<Velocity> vels = new ArrayList<>();
                    vels.add(Velocity.fromAngleAndSpeed(Math.toRadians(angle), speed));
                    data.velocities = vels;
                }
            }

            // ---------------------------------
            // Close last level
            // ---------------------------------
            if (data != null) {
                data.template = blockRows.toArray(new int[0][]);
                levels.add(new FileLevel(data));
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read level file", e);
        }

        return levels;
    }

    // ---------------------------------
    // Helpers
    // ---------------------------------
    private String value(String line) {
        return line.substring(line.indexOf(":") + 1).trim();
    }

    private int intValue(String line) {
        return Integer.parseInt(value(line));
    }
}
