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

//upstream Wondrous Resin slot: uncursed wand zaps can fire an extra cursed zap (cursed / neutral / positive)
public class LeithanienSceptre extends Trinket {

	public static final int NONE = 0;
	//normal cursed effect, may harm the caster
	public static final int CURSED = 1;
	//positive-only mode: never harms the caster or allies
	public static final int NEUTRAL = 2;
	//positive-only mode, limited to clearly beneficial effects
	public static final int POSITIVE = 3;

	@Override
	protected int upgradeEnergyCost() {
		//10 -> 15(25) -> 20(45)
		return 10+5*level();
	}

	@Override
	public String statsDesc() {
		int lvl = buffedLvl();
		return Messages.get(this, "stats_desc",
				Messages.decimalFormat("#.#", 100*cursedChance(lvl)),
				Messages.decimalFormat("#.#", 100*neutralChance(lvl)),
				Messages.decimalFormat("#.#", 100*positiveChance(lvl)));
	}

	public static float cursedChance( int level ){
		return level < 0 ? 0 : 0.05f*(level+1);
	}

	public static float neutralChance( int level ){
		return level < 0 ? 0 : 0.10f*(level+1);
	}

	public static float positiveChance( int level ){
		return level < 0 ? 0 : 0.10f*(level+1);
	}

	//one roll per uncursed wand zap, kinds are exclusive (25/50/75/100% total)
	public static int rollExtraZap(){
		int lvl = trinketLevel(LeithanienSceptre.class);
		if (lvl < 0) return NONE;
		float roll = Random.Float();
		if (roll < cursedChance(lvl)) return CURSED;
		roll -= cursedChance(lvl);
		if (roll < neutralChance(lvl)) return NEUTRAL;
		roll -= neutralChance(lvl);
		if (roll < positiveChance(lvl)) return POSITIVE;
		return NONE;
	}
}
