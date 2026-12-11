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

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FlavourBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.Image;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

//eating grants a short frenzy: less armor, more damage, a chance for surprise attacks, maybe a scroll of rage effect
public class SiracusanWrath extends Trinket {

	private static final float[] ARMOR = {0.2f, 0.4f, 0.6f, 0.8f};
	private static final float[] DAMAGE = {0.1f, 0.2f, 0.3f, 0.4f};
	private static final float[] SURPRISE = {0.075f, 0.15f, 0.225f, 0.3f};
	private static final float[] RAGE = {0.25f, 0.5f, 0.75f, 1f};
	public static final float DURATION = 15f;

	@Override
	protected int upgradeEnergyCost() {
		//6 -> 8(14) -> 10(24)
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		int lvl = Math.min(buffedLvl(), 3);
		return Messages.get(this, "stats_desc", (int)DURATION, Math.round(100*ARMOR[lvl]), Math.round(100*DAMAGE[lvl]),
				Messages.decimalFormat("#.#", 100*SURPRISE[lvl]), Math.round(100*RAGE[lvl]));
	}

	public static void onFoodEaten( Hero hero ){
		int lvl = trinketLevel(SiracusanWrath.class);
		if (lvl < 0) return;
		lvl = Math.min(lvl, 3);

		Buff.affect(hero, Wrath.class, DURATION).set(lvl);

		if (Random.Float() < RAGE[lvl]){
			for (Mob mob : Dungeon.level.mobs.toArray( new Mob[0] )) {
				mob.beckon( hero.pos );
				if (mob.alignment != Char.Alignment.ALLY && Dungeon.level.heroFOV[mob.pos]) {
					Buff.prolong(mob, Amok.class, 5f);
				}
			}
			GLog.w( Messages.get(SiracusanWrath.class, "roar") );
			hero.sprite.centerEmitter().start( Speck.factory( Speck.SCREAM ), 0.3f, 3 );
			Sample.INSTANCE.play( Assets.Sounds.CHALLENGE );
		}
	}

	public static float armorMultiplier( Char ch ){
		Wrath w = ch.buff(Wrath.class);
		return w == null ? 1f : 1f - ARMOR[w.level];
	}

	public static float damageMultiplier( Char ch ){
		Wrath w = ch.buff(Wrath.class);
		return w == null ? 1f : 1f + DAMAGE[w.level];
	}

	//set for the duration of one hero attack when it rolls a forced surprise attack
	public static boolean surpriseActive = false;

	public static void rollSurprise( Char attacker ){
		surpriseActive = false;
		if (attacker != Dungeon.hero) return;
		Wrath w = attacker.buff(Wrath.class);
		if (w != null && Random.Float() < SURPRISE[w.level]){
			surpriseActive = true;
		}
	}

	public static class Wrath extends FlavourBuff {

		{
			type = buffType.POSITIVE;
		}

		private int level = 0;

		public void set( int level ){
			this.level = level;
		}

		@Override
		public int icon() {
			return BuffIndicator.RAGE;
		}

		@Override
		public void tintIcon(Image icon) {
			icon.hardlight(1f, 0.3f, 0.3f);
		}

		@Override
		public float iconFadePercent() {
			return Math.max(0, (DURATION - visualcooldown()) / DURATION);
		}

		@Override
		public String desc() {
			return Messages.get(this, "desc", Math.round(100*ARMOR[level]), Math.round(100*DAMAGE[level]),
					Messages.decimalFormat("#.#", 100*SURPRISE[level]), dispTurns());
		}

		private static final String LEVEL = "level";

		@Override
		public void storeInBundle(Bundle bundle) {
			super.storeInBundle(bundle);
			bundle.put(LEVEL, level);
		}

		@Override
		public void restoreFromBundle(Bundle bundle) {
			super.restoreFromBundle(bundle);
			level = Math.min(bundle.getInt(LEVEL), 3);
		}
	}
}
