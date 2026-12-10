package com.shatteredpixel.shatteredpixeldungeon.items.Skill;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ActiveOriginium;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Light;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.FlameParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.PowerfulStrike;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Obfuscation;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Potential;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Swiftness;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Viscosity;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.particles.Emitter;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Callback;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;

abstract public class Skill extends Item {
    abstract public void doSkill();

    private Callback onActivate;

    //targeted skills pay their cost via activated() once a target is chosen, so cancelling is free
    public boolean targeted() {
        return false;
    }

    //checked before any charge is taken; a skill that would do nothing should warn and return false
    public boolean canUse() {
        return true;
    }

    //true if the cell holds a char other than the hero; otherwise warns (failed skills cost nothing)
    public static boolean checkTarget(Char ch) {
        if (ch == null || ch == Dungeon.hero) {
            GLog.w(Messages.get(Skill.class, "no_target"));
            return false;
        }
        return true;
    }

    public void setOnActivate(Callback onActivate) {
        this.onActivate = onActivate;
    }

    protected void activated() {
        if (onActivate != null) {
            Callback c = onActivate;
            onActivate = null;
            c.call();
        }
    }

    public String desc_wnd() {
        return Messages.get(this, "desc_wnd");
    }

    @Override
    public boolean isUpgradable() {
        return false;
    }

    @Override
    public boolean isIdentified() {
        return true;
    }


}
