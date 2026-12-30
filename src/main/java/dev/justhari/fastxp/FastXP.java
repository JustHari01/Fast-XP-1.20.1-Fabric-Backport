package dev.justhari.fastxp;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.*;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.*;

public final class FastXP implements ClientModInitializer {
    private final int[] rates = {5,5};
    private final Repeat repeat = new Repeat();

    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, access) -> {
            for (String name : new String[]{"cFastXPRate","cFastFillRate"}) {
                int index = name.equals("cFastXPRate") ? 0 : 1;
                dispatcher.register(literal(name).executes(ctx -> {
                    ctx.getSource().sendFeedback(Text.literal(name + " = " + rates[index]));
                    return rates[index];
                }).then(argument("rate", IntegerArgumentType.integer(0,50)).executes(ctx -> {
                    rates[index] = IntegerArgumentType.getInteger(ctx,"rate");
                    ctx.getSource().sendFeedback(Text.literal(name + " = " + rates[index]));
                    return 1;
                })));
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    private void tick(MinecraftClient c) {
        var p = c.player;
        if (p == null || c.world == null || c.interactionManager == null || c.currentScreen != null
            || !c.isWindowFocused() || !c.options.useKey.isPressed() || p.isSpectator() || !p.isAlive()) {
            repeat.release();
            return;
        }
        boolean cauldron = c.crosshairTarget instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK
            && c.world.getBlockState(hit.getBlockPos()).isOf(Blocks.WATER_CAULDRON);
        boolean fill = p.isHolding(Items.GLASS_BOTTLE) && (cauldron ||
            (p.raycast(c.interactionManager.getReachDistance(),1,true) instanceof BlockHitResult water
            && water.getType() == HitResult.Type.BLOCK && c.world.getFluidState(water.getBlockPos()).isIn(FluidTags.WATER)));
        int rate = rates[fill ? 1 : 0];
        repeat.run(rate, () -> {
            Hand hand = pick(c, fill);
            if (hand == null) return false;
            if (cauldron && fill) {
                var target = (BlockHitResult)c.crosshairTarget;
                return c.world.getBlockState(target.getBlockPos()).isOf(Blocks.WATER_CAULDRON)
                    && c.interactionManager.interactBlock(p,hand,target).isAccepted();
            }
            return c.interactionManager.interactItem(p,hand).isAccepted();
        });
    }

    private Hand pick(MinecraftClient c, boolean fill) {
        for (Hand h : Hand.values()) {
            var s = c.player.getStackInHand(h);
            if (s.isEmpty() || c.player.getItemCooldownManager().isCoolingDown(s.getItem())) continue;
            if (fill ? s.isOf(Items.GLASS_BOTTLE) : s.isOf(Items.EXPERIENCE_BOTTLE)
                || s.isOf(Items.SNOWBALL) || s.isOf(Items.EGG) || s.isOf(Items.SPLASH_POTION)
                || s.isOf(Items.LINGERING_POTION)) return h;
        }
        return null;
    }
}
