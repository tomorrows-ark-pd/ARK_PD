/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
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

package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.HeroSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

public class HeroDisguise extends FlavourBuff {

	{
		announced = true;
	}

	//disguise = an operator's default look (cls, skin 0) or one of the skins (skin 1..SKIN_COUNT, cls unused)
	private HeroClass cls = null;
	private int skin = 0;

	public static float DURATION = 1000f;

	public String disguiseName(){
		if (skin > 0) return Messages.get(this, "skin_" + skin);
		return cls == null ? null : cls.title();
	}

	private String disguiseSheet(){
		if (skin > 0) return HeroClass.skinSheet(skin);
		return cls == null ? null : cls.spritesheet_de();
	}

	//random look other than the current one: every operator's default sprite plus every skin
	private void roll(Hero hero){
		int options = HeroClass.values().length + HeroClass.SKIN_COUNT;
		do {
			int pick = Random.Int(options);
			if (pick < HeroClass.values().length){
				cls = HeroClass.values()[pick];
				skin = 0;
			} else {
				cls = null;
				skin = pick - HeroClass.values().length + 1;
			}
		} while (hero.CharSkin == 0 ? (skin == 0 && cls == hero.heroClass) : skin == hero.CharSkin);
	}

	@Override
	public int icon() {
		return BuffIndicator.SHADOWS; //placeholder until a disguise icon exists
	}

	@Override
	public float iconFadePercent() {
		return Math.max(0, (DURATION - visualcooldown()) / DURATION);
	}

	@Override
	public void fx(boolean on) {
		if (target instanceof Hero && target.sprite instanceof HeroSprite){
			if (cls == null && skin == 0) roll((Hero) target);
			((HeroSprite)target.sprite).disguise(on ? disguiseSheet() : null);
		}
	}

	private static final String CLASS = "class";
	private static final String SKIN = "skin";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		if (cls != null) bundle.put(CLASS, cls);
		bundle.put(SKIN, skin);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		cls = bundle.contains(CLASS) ? bundle.getEnum(CLASS, HeroClass.class) : null;
		skin = bundle.getInt(SKIN);
	}
}
