package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;

public class MeatPower_Chargrilled extends FlavourBuff {
    public static final float DURATION = 300f;
    {
        type = Buff.buffType.POSITIVE;
    }

    @Override
    public int icon() { return BuffIndicator.UPGRADE; }
}
