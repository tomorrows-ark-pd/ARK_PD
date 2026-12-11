/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2024 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Healing;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Viscosity;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Random;

//hero heals that raise HP hurt nearby enemies; overheal comes back as deferred damage to the hero
public class ThornRing extends Trinket {

	private static final float[] THORNS = {0.25f, 0.5f, 0.75f, 1f};
	private static final float[] BACKLASH = {0.2f, 0.4f, 0.6f, 0.8f};
	private static final int RANGE = 2;

	@Override
	protected boolean costlyUpgrade() {
		return true;
	}

	@Override
	protected int upgradeEnergyCost() {
		//10 -> 15(25) -> 20(45)
		return 10+5*level();
	}

	@Override
	public String statsDesc() {
		int lvl = Math.min(buffedLvl(), 3);
		return Messages.get(this, "stats_desc", Math.round(100*THORNS[lvl]), RANGE, Math.round(100*BACKLASH[lvl]));
	}

	//called by Char.heal for the hero only; natural regen never routes here
	public static void onHeal( Char hero, int restored, int overheal ){
		int lvl = trinketLevel(ThornRing.class);
		if (lvl < 0) return;
		lvl = Math.min(lvl, 3);

		int dmg = roll(restored * THORNS[lvl]);
		if (dmg > 0) {
			ThornRing src = Dungeon.hero.belongings.getItem(ThornRing.class);
			for (Mob mob : Dungeon.level.mobs.toArray(new Mob[0])) {
				if (mob.alignment == Char.Alignment.ENEMY && mob.isAlive()
						&& Dungeon.level.distance(hero.pos, mob.pos) <= RANGE
						&& hero.fieldOfView != null && hero.fieldOfView[mob.pos]) {
					mob.damage(dmg, src);
					if (mob.sprite != null) mob.sprite.burst(0xFF3A7D2C, 4);
				}
			}
		}

		int back = roll(overheal * BACKLASH[lvl]);
		if (back > 0) {
			Buff.affect(hero, Backlash.class).prolong(back);
		}
	}

	//stochastic rounding so small heals still matter on average
	private static int roll( float amount ){
		int whole = (int)amount;
		return whole + (Random.Float() < amount - whole ? 1 : 0);
	}

	public static class Backlash extends Viscosity.DeferedDamage {

		//holds while a heal-over-time is running, then hits all at once
		@Override
		public boolean act() {
			if (target.isAlive() && target.buff(Healing.class) != null) {
				spend( TICK );
				return true;
			}
			if (target.isAlive()) {
				target.damage( damage, this );
				if (target == Dungeon.hero && !target.isAlive()) {
					Dungeon.fail( getClass() );
					GLog.n( Messages.get(this, "ondeath") );
				}
			}
			detach();
			return true;
		}
	}
}
