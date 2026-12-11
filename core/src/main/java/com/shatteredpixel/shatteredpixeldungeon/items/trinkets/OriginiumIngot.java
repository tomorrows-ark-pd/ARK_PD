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

//upstream Mimic Tooth slot: more and stealthier mimics with better loot, Duck Lord spawns
public class OriginiumIngot extends Trinket {

	//stealth tiers: lvl 0+ chest border, hidden from mind vision, visible out of view; 1+ exact chest art; 2+ no tell animation; 3+ no examine hint
	public static final int STEALTH_CHEST_ART = 1;
	public static final int STEALTH_NO_ANIM = 2;
	public static final int STEALTH_NO_HINT = 3;

	@Override
	protected int upgradeEnergyCost() {
		//6 -> 8(14) -> 10(24)
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		int lvl = buffedLvl();
		String desc = Messages.get(this, "stats_desc",
				Messages.decimalFormat("#.##", mimicChanceMultiplier(lvl)),
				Math.round(100*(surpriseDamageMultiplier(lvl)-1f)),
				Messages.decimalFormat("#.##", 100*duckLordChance(lvl)));
		desc += "\n\n" + Messages.get(this, "stealth_" + Math.min(Math.max(lvl, 0), 3));
		return desc;
	}

	public static int stealthLevel(){
		return trinketLevel(OriginiumIngot.class);
	}

	public static float mimicChanceMultiplier(){
		return mimicChanceMultiplier(trinketLevel(OriginiumIngot.class));
	}

	public static float mimicChanceMultiplier( int level ){
		if (level < 0) return 1f;
		return 1.5f + 0.5f*level;
	}

	public static float surpriseDamageMultiplier(){
		return surpriseDamageMultiplier(trinketLevel(OriginiumIngot.class));
	}

	public static float surpriseDamageMultiplier( int level ){
		if (level < 0) return 1f;
		return 1.25f + 0.25f*level;
	}

	public static float duckLordChance(){
		return duckLordChance(trinketLevel(OriginiumIngot.class));
	}

	public static float duckLordChance( int level ){
		if (level < 0) return 0f;
		return 0.125f + 0.125f*level;
	}
}
