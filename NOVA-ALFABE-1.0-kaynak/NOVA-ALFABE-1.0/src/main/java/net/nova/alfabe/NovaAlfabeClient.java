package net.nova.alfabe;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class NovaAlfabeClient implements ClientModInitializer {
    private static final String[] TURKISH_ALPHABET = {
        "A", "B", "C", "Ç", "D", "E", "F", "G", "Ğ", "H",
        "I", "İ", "J", "K", "L", "M", "N", "O", "Ö", "P",
        "R", "S", "Ş", "T", "U", "Ü", "V", "Y", "Z"
    };

    private static final int RADIUS = 8;
    private static final int ROUND_TICKS = 200; // 10 saniye, 20 TPS
    private static final Random RANDOM = new Random();

    private final Map<BlockPos, BlockState> hiddenBlocks = new LinkedHashMap<>();
    private int ticksLeft = 0;
    private String currentLetter = "";
    private boolean active = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.level == null || client.player == null) {
                restoreBlocks(client.level);
                active = false;
                return;
            }

            if (!active) {
                startRound(client);
                return;
            }

            if (--ticksLeft <= 0) {
                restoreBlocks(client.level);
                startRound(client);
            }
        });
    }

    private void startRound(Minecraft client) {
        Level level = client.level;
        if (level == null || client.player == null) return;

        currentLetter = TURKISH_ALPHABET[RANDOM.nextInt(TURKISH_ALPHABET.length)];
        ticksLeft = ROUND_TICKS;
        active = true;

        client.gui.setTitle(Component.literal("§6NOVA ALFABE"));
        client.gui.setSubtitle(Component.literal("§eHarf: §f" + currentLetter + "   §7|   10 saniye"));

        BlockPos center = client.player.blockPosition();
        List<BlockPos> toHide = new ArrayList<>();

        for (BlockPos pos : BlockPos.betweenClosed(
                center.offset(-RADIUS, -RADIUS, -RADIUS),
                center.offset(RADIUS, RADIUS, RADIUS))) {
            if (!level.isLoaded(pos)) continue;

            BlockState state = level.getBlockState(pos);
            if (state.isAir() || state.getDestroySpeed(level, pos) < 0) continue;

            String localizedName = state.getBlock().getName().getString()
                    .toUpperCase(java.util.Locale.forLanguageTag("tr-TR"));

            if (!localizedName.contains(currentLetter)) {
                toHide.add(pos.immutable());
            }
        }

        for (BlockPos pos : toHide) {
            BlockState original = level.getBlockState(pos);
            hiddenBlocks.put(pos, original);
            level.setBlock(pos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
        }
    }

    private void restoreBlocks(Level level) {
        if (level != null) {
            for (Map.Entry<BlockPos, BlockState> entry : hiddenBlocks.entrySet()) {
                if (level.isLoaded(entry.getKey())) {
                    level.setBlock(entry.getKey(), entry.getValue(), 3);
                }
            }
        }
        hiddenBlocks.clear();
    }
}
