package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;

public class RageThrowCooldown extends FlavourBuff {
    public static final float DURATION = 240f;

    @Override
    public int icon() {
        return BuffIndicator.WEAPON;
    }

    @Override
    public float iconFadePercent() {
        return Math.max(0, (DURATION - visualcooldown()) / DURATION);
    }
}
