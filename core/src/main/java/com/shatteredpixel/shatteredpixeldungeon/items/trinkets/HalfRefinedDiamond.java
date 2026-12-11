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
import com.watabou.utils.Random;

//upstream Parchment Scrap slot: dropped equipment can roll higher levels, but is cursed more often
public class HalfRefinedDiamond extends Trinket {

	private static final float[] CURSE = {1.5f, 2f, 2.5f, 3f};
	//level roll tables (%), index = +0, +1, ...; the cap (+3..+6) is always 2%
	private static final float[][] GEAR_ROLLS = {
			{70, 22, 6, 2},
			{65, 23, 7, 3, 2},
			{59, 24, 8, 4, 3, 2},
			{52, 25, 9, 5, 4, 3, 2}};
	private static final float[][] RING_WAND_ROLLS = {
			{63, 28, 7, 2},
			{58, 29, 8, 3, 2},
			{52, 30, 9, 4, 3, 2},
			{45, 31, 10, 5, 4, 3, 2}};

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
		return Messages.get(this, "stats_desc", 3+lvl, Messages.decimalFormat("#.#", CURSE[lvl]));
	}

	//replaces the normal level roll n with the trinket's table (weapons/armor or rings/wands)
	public static int levelRoll( int n, boolean ringOrWand ){
		int lvl = trinketLevel(HalfRefinedDiamond.class);
		if (lvl < 0) return n;
		lvl = Math.min(lvl, 3);
		return Random.chances(ringOrWand ? RING_WAND_ROLLS[lvl] : GEAR_ROLLS[lvl]);
	}

	public static float curseChanceMultiplier(){
		int lvl = trinketLevel(HalfRefinedDiamond.class);
		if (lvl < 0) return 1f;
		return CURSE[Math.min(lvl, 3)];
	}
}
