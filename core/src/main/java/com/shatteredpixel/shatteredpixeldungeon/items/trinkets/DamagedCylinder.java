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

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.KindOfWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.GunWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.watabou.noosa.audio.Sample;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Random;

//guns, thrown weapons, staffs and long-reach weapons hit harder, but can misfire
public class DamagedCylinder extends Trinket {

	private static final float[] DAMAGE = {0.25f, 0.4f, 0.55f, 0.7f};
	private static final float[] MISFIRE = {0.1f, 0.15f, 0.2f, 0.25f};
	//reach must be above this for a melee weapon to count
	private static final int MIN_REACH = 2;

	@Override
	protected int upgradeEnergyCost() {
		//6 -> 8(14) -> 10(24)
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		int lvl = Math.min(buffedLvl(), 3);
		return Messages.get(this, "stats_desc", Math.round(100*DAMAGE[lvl]), Math.round(100*MISFIRE[lvl]));
	}

	private static int activeLevel(){
		return Math.min(trinketLevel(DamagedCylinder.class), 3);
	}

	public static boolean appliesToHeroAttack( Hero hero ){
		KindOfWeapon wep = hero.belongings.attackingWeapon();
		return wep instanceof GunWeapon || wep instanceof MissileWeapon
				|| (wep instanceof Weapon && wep.reachFactor(hero) > MIN_REACH);
	}

	public static float damageMultiplier( Object src ){
		int lvl = activeLevel();
		if (lvl < 0) return 1f;
		if (src instanceof Wand || (src == Dungeon.hero && appliesToHeroAttack(Dungeon.hero))){
			return 1f + DAMAGE[lvl];
		}
		return 1f;
	}

	//rolls a misfire and shows it; the caller still uses up the shot, charge or turn
	public static boolean misfire( Char user ){
		int lvl = activeLevel();
		if (lvl < 0 || Random.Float() >= MISFIRE[lvl]) return false;
		if (user.sprite != null){
			user.sprite.showStatus(CharSprite.NEGATIVE, Messages.get(DamagedCylinder.class, "misfire"));
		}
		if (user == Dungeon.hero) GLog.w(Messages.get(DamagedCylinder.class, "misfire_log"));
		Sample.INSTANCE.play(Assets.Sounds.MISS);
		return true;
	}
}
