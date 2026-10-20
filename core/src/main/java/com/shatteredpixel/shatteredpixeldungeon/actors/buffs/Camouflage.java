package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.watabou.utils.BArray;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.PathFinder;

public class Camouflage extends Invisibility {
    {
        announced = false;
    }

    @Override
    public boolean attachTo( Char target ) {
        return super.attachTo(target);
    }

    @Override
    public void detach() {
        if (target.invisible > 0)
            target.invisible--;
        super.detach();
    }

    @Override
    public boolean act() {
        if (!(target instanceof Hero) && heroDetects(target))
            Buff.detach(target, Camouflage.class);
        return super.act();
    }

    public static boolean CamoFlageEnemy(Char mob) {
        return mob.buff(Camouflage.class) == null
                && Dungeon.level.distance(mob.pos, Dungeon.hero.pos) != 1
                && !heroDetects(mob);
    }

    public static boolean heroDetects(Char mob) {
        if (Dungeon.hero.buff(Light.class) != null) return true;
        if (Dungeon.hero.buff(MindVision.class) != null) return true;
        for (TalismanOfForesight.CharAwareness b : Dungeon.hero.buffs(TalismanOfForesight.CharAwareness.class)) {
            if (b.charID == mob.id()) return true;
        }
        return false;
    }

    //ends the hero's Camouflage once an enemy is within 2 tiles, checked right after each hero turn
    public static class HeroReveal extends Buff {
        {
            actPriority = HERO_PRIO - 1;
        }

        @Override
        public boolean act() {
            if (target.buff(Camouflage.class) == null) {
                detach();
                return true;
            }

            PathFinder.buildDistanceMap(target.pos, BArray.not(Dungeon.level.solid, null), 2);
            for (int cell = 0; cell < PathFinder.distance.length; cell++) {
                if (PathFinder.distance[cell] < Integer.MAX_VALUE) {
                    Char ch = Actor.findChar(cell);
                    if (ch != null && ch != target && ch.alignment == Char.Alignment.ENEMY) {
                        Buff.detach(target, Camouflage.class);
                        detach();
                        return true;
                    }
                }
            }

            spend(TICK);
            return true;
        }
    }
}
