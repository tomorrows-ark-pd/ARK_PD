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
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

//every character, enemies included: stronger alone, weaker with an ally within 8 cells
public class BlackTulip extends Trinket {

	private static final float[] EVASION = {0.1f, 0.2f, 0.3f, 0.4f};
	private static final float[] SURPRISE = {0.15f, 0.3f, 0.45f, 0.6f};
	private static final int ALLY_RANGE = 8;

	@Override
	protected int upgradeEnergyCost() {
		//6 -> 8(14) -> 10(24)
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		int lvl = Math.min(buffedLvl(), 3);
		return Messages.get(this, "stats_desc", Math.round(100*EVASION[lvl]), Math.round(100*SURPRISE[lvl]), ALLY_RANGE);
	}

	public static float evasionFactor( Char ch ){
		int lvl = trinketLevel(BlackTulip.class);
		if (lvl < 0 || ch == null) return 1f;
		lvl = Math.min(lvl, 3);
		return hasAllyNear(ch) ? 1f - EVASION[lvl] : 1f + EVASION[lvl];
	}

	public static float surpriseDamageFactor( Char attacker ){
		int lvl = trinketLevel(BlackTulip.class);
		if (lvl < 0 || attacker == null || hasAllyNear(attacker)) return 1f;
		return 1f + SURPRISE[Math.min(lvl, 3)];
	}

	private static boolean hasAllyNear( Char ch ){
		if (Dungeon.level == null || ch.alignment == Char.Alignment.NEUTRAL) return false;
		for (Char other : Actor.chars()){
			if (other != ch && other.isAlive() && other.alignment == ch.alignment
					&& Dungeon.level.distance(ch.pos, other.pos) <= ALLY_RANGE){
				return true;
			}
		}
		return false;
	}
}
