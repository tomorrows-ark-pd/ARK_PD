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

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

//upstream Trap Mechanism slot: more exp and better searching, but more hidden traps and more alert enemies
public class CursedWarChronicles extends Trinket {

	private static final float[] EXP = {0.1f, 0.15f, 0.2f, 0.25f};
	private static final float[] SEARCH = {0.2f, 0.4f, 0.6f, 0.8f};
	private static final float[] TRAPS = {0.25f, 0.5f, 0.75f, 1f};
	private static final float[] DETECTION = {0.25f, 0.5f, 0.75f, 1f};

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
		return Messages.get(this, "stats_desc", Math.round(100*EXP[lvl]), Math.round(100*SEARCH[lvl]),
				Math.round(100*TRAPS[lvl]), Math.round(100*DETECTION[lvl]));
	}

	private static float bonus( float[] table ){
		int lvl = trinketLevel(CursedWarChronicles.class);
		if (lvl < 0) return 0f;
		return table[Math.min(lvl, 3)];
	}

	public static float expMultiplier(){
		return 1f + bonus(EXP);
	}

	public static float searchChanceMultiplier(){
		return 1f + bonus(SEARCH);
	}

	public static float hiddenTrapMultiplier(){
		return 1f + bonus(TRAPS);
	}

	public static float detectionRangeMultiplier(){
		return 1f + bonus(DETECTION);
	}
}
