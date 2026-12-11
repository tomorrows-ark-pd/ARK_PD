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
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

//every character, enemies included, attacks faster for each 200 gold the hero holds
public class GoldenChalice extends Trinket {

	private static final float[] BONUS = {0.05f, 0.075f, 0.1f, 0.15f};
	private static final int GOLD_STEP = 200;

	@Override
	protected int upgradeEnergyCost() {
		//6 -> 8(14) -> 10(24)
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		int lvl = Math.min(buffedLvl(), 3);
		float bonus = attackSpeedFactor(lvl)-1f;
		return Messages.get(this, "stats_desc", GOLD_STEP, Messages.decimalFormat("#.#", 100*BONUS[lvl]),
				Messages.decimalFormat("#.#", 100*bonus), Messages.decimalFormat("#.#", 50*bonus));
	}

	public static float attackSpeedFactor(){
		return attackSpeedFactor(trinketLevel(GoldenChalice.class));
	}

	//hero and allies get the full bonus, everyone else half
	public static float attackSpeedFactor( Char ch ){
		float f = attackSpeedFactor();
		if (ch == null || ch == Dungeon.hero || ch.alignment == Char.Alignment.ALLY) return f;
		return 1f + (f-1f)/2f;
	}

	public static float attackSpeedFactor( int lvl ){
		if (lvl < 0) return 1f;
		lvl = Math.min(lvl, 3);
		return 1f + BONUS[lvl] * (Dungeon.gold / GOLD_STEP);
	}
}
