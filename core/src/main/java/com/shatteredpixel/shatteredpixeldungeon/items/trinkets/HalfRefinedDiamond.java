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
	//chance to keep climbing past the normal +2 roll, per extra level
	private static final int EXTRA_STEP_ODDS = 3;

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

	//extends a +2 level roll towards the trinket's cap (+3 at lvl 0 ... +6 at lvl 3)
	public static int extendLevelRoll( int n ){
		int lvl = trinketLevel(HalfRefinedDiamond.class);
		if (lvl < 0 || n < 2) return n;
		int cap = 3 + Math.min(lvl, 3);
		while (n < cap && Random.Int(EXTRA_STEP_ODDS) == 0){
			n++;
		}
		return n;
	}

	public static float curseChanceMultiplier(){
		int lvl = trinketLevel(HalfRefinedDiamond.class);
		if (lvl < 0) return 1f;
		return CURSE[Math.min(lvl, 3)];
	}
}
