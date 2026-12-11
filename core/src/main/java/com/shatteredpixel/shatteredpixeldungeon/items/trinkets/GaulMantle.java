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
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

import java.util.ArrayList;

//upstream Mossy Clump
public class GaulMantle extends Trinket {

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
		float chance = overrideNormalLevelChance(buffedLvl());
		return Messages.get(this, "stats_desc", Messages.decimalFormat("#.#", 100*chance/3f), Messages.decimalFormat("#.#", 200*chance/3f));
	}

	public static float overrideNormalLevelChance(){
		return overrideNormalLevelChance(trinketLevel(GaulMantle.class));
	}

	public static float overrideNormalLevelChance( int level ){
		if (level == -1){
			return 0f;
		} else {
			return 0.25f + 0.25f*level;
		}
	}

	//true for grass, false for water; a shuffled 2:4 deck keeps the RNG a little consistent
	private ArrayList<Boolean> levelFeels = new ArrayList<>();
	private int shuffles = 0;

	public static Level.Feeling getNextFeeling(){
		GaulMantle mantle = Dungeon.hero.belongings.getItem(GaulMantle.class);
		if (mantle == null) {
			return Level.Feeling.NONE;
		}
		if (mantle.levelFeels.isEmpty()){
			Random.pushGenerator(Dungeon.seed+1);
				mantle.levelFeels.add(true);
				mantle.levelFeels.add(true);
				mantle.levelFeels.add(false);
				mantle.levelFeels.add(false);
				mantle.levelFeels.add(false);
				mantle.levelFeels.add(false);
				for (int i = 0; i <= mantle.shuffles; i++) {
					Random.shuffle(mantle.levelFeels);
				}
				mantle.shuffles++;
			Random.popGenerator();
		}

		return mantle.levelFeels.remove(0) ? Level.Feeling.GRASS : Level.Feeling.WATER;
	}

	private static final String FEELS = "feels";
	private static final String SHUFFLES = "shuffles";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		if (!levelFeels.isEmpty()){
			boolean[] storeFeels = new boolean[levelFeels.size()];
			for (int i = 0; i < storeFeels.length; i++){
				storeFeels[i] = levelFeels.get(i);
			}
			bundle.put(FEELS, storeFeels);
		}
		bundle.put( SHUFFLES, shuffles );
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		levelFeels.clear();
		if (bundle.contains(FEELS)){
			for (boolean b : bundle.getBooleanArray(FEELS)){
				levelFeels.add(b);
			}
		}
		shuffles = bundle.getInt( SHUFFLES );
	}
}
