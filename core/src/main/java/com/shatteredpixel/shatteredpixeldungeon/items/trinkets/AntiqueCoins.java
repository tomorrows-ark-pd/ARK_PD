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

//hero's outgoing damage: 50% boosted, 50% reduced
public class AntiqueCoins extends Trinket {

	private static final float[] HIGH = {1.25f, 1.5f, 1.75f, 2.0f};
	private static final float[] LOW = {0.8f, 0.6f, 0.4f, 0.2f};

	@Override
	protected int upgradeEnergyCost() {
		//6 -> 8(14) -> 10(24)
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		int lvl = Math.min(buffedLvl(), 3);
		return Messages.get(this, "stats_desc", Messages.decimalFormat("#.##", HIGH[lvl]), Messages.decimalFormat("#.##", LOW[lvl]));
	}

	public static int modifyDamage( int dmg ){
		int lvl = trinketLevel(AntiqueCoins.class);
		if (lvl < 0 || dmg <= 0) return dmg;
		lvl = Math.min(lvl, 3);
		float mult = Random.Int(2) == 0 ? HIGH[lvl] : LOW[lvl];
		return Math.max(1, Math.round(dmg * mult));
	}
}
