package Blocks;
import Game.*;
import PowerUps.*;

import java.util.HashMap;
import java.util.Map;

public class BlockDropConfig {

    private Map<Integer, Map<PowerUpType, Double>> dropRates = new HashMap<>();

    public void setDropRate(int blockType, PowerUpType type, double chance) {
        dropRates
                .computeIfAbsent(blockType, k -> new HashMap<>())
                .put(type, chance);
    }

    public PowerUpType rollFor(int blockType) {
        if (!dropRates.containsKey(blockType)) return null;

        Map<PowerUpType, Double> table = dropRates.get(blockType);

        double r = Math.random();
        double cumulative = 0;

        for (var entry : table.entrySet()) {
            cumulative += entry.getValue();
            if (r <= cumulative) return entry.getKey();
        }

        return null;
    }
}
