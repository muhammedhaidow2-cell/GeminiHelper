package com.geminihelper.entity;

import com.geminihelper.ai.GeminiApiClient;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class GeminiAssistantEntity extends PathfinderMob {
    private Player owner;

    public GeminiAssistantEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.30D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 10.0F));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && owner != null && owner.isAlive()) {
            double distSqr = this.distanceToSqr(owner);
            if (distSqr > 16.0D) {
                this.getNavigation().moveTo(owner, 1.25D);
            }
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!this.level().isClientSide && hand == InteractionHand.MAIN_HAND) {
            this.owner = player;
            player.sendSystemMessage(Component.literal("§b[Gemini]: §fNe istersiniz efendim?"));

            String apiKey = System.getenv("GEMINI_API_KEY");
            if (apiKey == null || apiKey.isBlank()) {
                player.sendSystemMessage(Component.literal("§e[Gemini]: §7API anahtarı bulunamadı (GEMINI_API_KEY)."));
                return InteractionResult.SUCCESS;
            }

            GeminiApiClient.askTurkish(apiKey, "Oyuncuya kısaca yardım teklif et.")
                    .whenComplete((resp, err) -> {
                        if (err != null) {
                            player.sendSystemMessage(Component.literal("§c[Gemini]: §7Bağlantı hatası."));
                            return;
                        }
                        player.sendSystemMessage(Component.literal("§b[Gemini]: §f" + GeminiApiClient.extractText(resp)));
                    });
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }
}
