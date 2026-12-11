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
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ShieldBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.watabou.utils.Bundle;

//much lower max HP, traded for a large self-refilling shield and less damage taken
public class KingsArmor extends Trinket {

	private static final float[] HT_LOSS = {0.5f, 0.6f, 0.7f, 0.8f};
	private static final float[] SHIELD_PER_TURN = {0.01f, 0.02f, 0.03f, 0.04f};
	private static final float[] SHIELD_CAP = {0.8f, 1.6f, 2.4f, 3.2f};
	private static final float[] DAMAGE_CUT = {0.05f, 0.1f, 0.15f, 0.2f};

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
		return Messages.get(this, "stats_desc", Math.round(100*HT_LOSS[lvl]), Math.round(100*SHIELD_PER_TURN[lvl]),
				Math.round(100*SHIELD_CAP[lvl]), Math.round(100*DAMAGE_CUT[lvl]));
	}

	@Override
	public boolean doPickUp(Hero hero, int pos) {
		if (super.doPickUp(hero, pos)){
			Buff.affect(hero, Tracker.class);
			return true;
		}
		return false;
	}

	public static float HTMultiplier(){
		int lvl = trinketLevel(KingsArmor.class);
		return lvl < 0 ? 1f : 1f - HT_LOSS[Math.min(lvl, 3)];
	}

	public static float damageMultiplier(){
		int lvl = trinketLevel(KingsArmor.class);
		return lvl < 0 ? 1f : 1f - DAMAGE_CUT[Math.min(lvl, 3)];
	}

	//attached from Regeneration and on pickup; keeps HT in sync and refills the shield every turn
	public static class Tracker extends Buff {

		{
			revivePersists = true;
		}

		private int lastLevel = -2;
		private float partialShield = 0;

		@Override
		public boolean act() {
			int lvl = trinketLevel(KingsArmor.class);
			if (lvl != lastLevel && target instanceof Hero){
				lastLevel = lvl;
				((Hero) target).updateHT(false);
			}
			if (lvl < 0){
				Buff.detach(target, Shield.class);
				detach();
				return true;
			}
			lvl = Math.min(lvl, 3);

			int cap = Math.round(target.HT * SHIELD_CAP[lvl]);
			Shield shield = Buff.affect(target, Shield.class);
			if (shield.shielding() < cap){
				partialShield += target.HT * SHIELD_PER_TURN[lvl];
				int gain = (int)partialShield;
				partialShield -= gain;
				if (gain > 0) shield.incShield(Math.min(gain, cap - shield.shielding()));
			} else {
				partialShield = 0;
			}
			if (shield.shielding() <= 0) shield.detach();

			spend(TICK);
			return true;
		}

		private static final String LAST_LEVEL = "last_level";
		private static final String PARTIAL = "partial";

		@Override
		public void storeInBundle(Bundle bundle) {
			super.storeInBundle(bundle);
			bundle.put(LAST_LEVEL, lastLevel);
			bundle.put(PARTIAL, partialShield);
		}

		@Override
		public void restoreFromBundle(Bundle bundle) {
			super.restoreFromBundle(bundle);
			lastLevel = bundle.getInt(LAST_LEVEL);
			partialShield = bundle.getFloat(PARTIAL);
		}
	}

	public static class Shield extends ShieldBuff {

		{
			type = buffType.POSITIVE;
		}

		@Override
		public boolean act() {
			spend(TICK);
			return true;
		}
	}

	public static void checkTracker( Char ch ){
		if (ch == Dungeon.hero && ch.buff(Tracker.class) == null && trinketLevel(KingsArmor.class) >= 0){
			Buff.affect(ch, Tracker.class);
		}
	}
}
