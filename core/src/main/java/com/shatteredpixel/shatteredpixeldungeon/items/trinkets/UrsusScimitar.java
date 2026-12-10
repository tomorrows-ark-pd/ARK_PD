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

//upstream Rat Skull slot: rare mob alts spawn more often
public class UrsusScimitar extends Trinket {

	@Override
	protected int upgradeEnergyCost() {
		//6 -> 8(14) -> 10(24)
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		int lvl = buffedLvl();
		return Messages.get(this, "stats_desc",
				(int)rareChanceMultiplier(lvl),
				Messages.decimalFormat("#.#", halfMultiplier(rareChanceMultiplier(lvl))));
	}

	public static float rareChanceMultiplier(){
		return rareChanceMultiplier(trinketLevel(UrsusScimitar.class));
	}

	public static float rareChanceMultiplier( int level ){
		if (level < 0) return 1f;
		return 2f + level;
	}

	//crystal mimics and armored statues get half the bonus
	public static float halfChanceMultiplier(){
		return halfMultiplier(rareChanceMultiplier());
	}

	private static float halfMultiplier( float full ){
		return 1f + (full - 1f)/2f;
	}
}
