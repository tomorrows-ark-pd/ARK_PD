package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;

public class Rose_Force extends FlavourBuff {
    public static final float DURATION = 10f;
    {
        type = buffType.POSITIVE;
    }

    @Override
    public int icon() { return BuffIndicator.FURY; }
}
