package net.hazen.elemental_synergies.ESUtilities;

import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.damage.SpellDamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ESSpellDamageSource extends SpellDamageSource {

    AbstractSpell spell;
    int brimstoneFireTime;
    int holyFireTime;
    int iFrames = -1;

    private ESSpellDamageSource(@NotNull Entity directEntity, @NotNull Entity causingEntity, @Nullable Vec3 damageSourcePosition, AbstractSpell spell) {
        super(directEntity, causingEntity, damageSourcePosition, spell);
        this.spell = spell;
    }

    public static ESSpellDamageSource source(@NotNull Entity directEntity, @NotNull Entity causingEntity, @NotNull AbstractSpell spell) {
        return new ESSpellDamageSource(directEntity, causingEntity, null, spell);
    }

    public ESSpellDamageSource setHolyFireTicks(int holyFireTicks) {
        this.holyFireTime = holyFireTicks;
        return this;
    }

    public ESSpellDamageSource setBrimstoneFireTicks(int brimstoneFireTicks) {
        this.brimstoneFireTime = brimstoneFireTicks;
        return this;
    }

    public int getHolyFireTime() {
        return this.holyFireTime;
    }

    public int getBrimstoneFireTime() {
        return this.brimstoneFireTime;
    }

    @Override
    public int getIFrames() {
        return this.iFrames;
    }

    @Override
    public boolean hasPostHitEffects() {
        return this.getHolyFireTime() > 0 || this.getBrimstoneFireTime() > 0;
    }
}