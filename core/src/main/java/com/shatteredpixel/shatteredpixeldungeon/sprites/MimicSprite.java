/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2021 Evan Debenham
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

package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mimic;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.OriginiumIngot;
import com.watabou.noosa.TextureFilm;

public class MimicSprite extends MobSprite {

	private Animation hiding;
	//Originium Ingot +0: chest border added; +1: exact chest item art
	private Animation borderHiding;
	private Animation stealthHiding;
	//static chest frame, no tell animation (Originium Ingot +2)
	protected Animation advancedHiding;

	{
		//adjust shadow slightly to account for 1 empty bottom pixel (used for border while hiding)
		perspectiveRaise    = 5 / 16f; //5 pixels
		shadowWidth         = 1f;
		shadowOffset        = -0.4f;
	}

	protected int texOffset(){
		return 0;
	}

	public MimicSprite() {
		super();

		int c = texOffset();

		texture( Assets.Sprites.MIMIC );

		TextureFilm frames = new TextureFilm( texture, 32, 32 );

		//row 3: chest item art per mimic type (cols 0-2), bordered hiding frame (cols 3-5)
		int d = 90 + c/30;
		hiding = hidingAnim( frames, 0+c, c );
		borderHiding = hidingAnim( frames, d+3, c );
		stealthHiding = hidingAnim( frames, d, c );

		advancedHiding = new Animation( 1, true );
		advancedHiding.frames( frames, d );

		idle = new Animation( 5, true );
		idle.frames( frames, 2+c, 2+c, 2+c, 3+c, 3+c );

		run = new Animation( 10, true );
		run.frames( frames, 6+c, 7+c, 8+c, 9+c, 10+c, 11+c, 12+c );

		attack = new Animation( 15, false );
		attack.frames( frames, 13+c, 14+c, 15+c, 16+c, 17+c, 18+c );

		die = new Animation( 12, false );
		die.frames( frames, 19+c, 20+c, 21+c, 22+c, 23+c, 24+c, 25+c, 26+c, 27+c, 28+c );

		play( idle );
	}
	
	//still frame for 43 ticks, then the tell
	private static Animation hidingAnim( TextureFilm frames, int still, int c ){
		Object[] f = new Object[49];
		for (int i = 0; i < 43; i++) f[i] = still;
		int[] tell = {1+c, 2+c, 3+c, 4+c, 5+c, 1+c};
		for (int i = 0; i < 6; i++) f[43+i] = tell[i];
		Animation a = new Animation( 8, true );
		a.frames( frames, f );
		return a;
	}

	@Override
	public void linkVisuals(Char ch) {
		super.linkVisuals(ch);
		if (ch.alignment == Char.Alignment.NEUTRAL) {
			hideMimic(ch);
		}
	}

	//real chests never face left, so a mirrored label would give the mimic away (+1)
	private boolean chestFacing(){
		return curAnim != null && (curAnim == stealthHiding || curAnim == advancedHiding);
	}

	@Override
	public void turnTo(int from, int to) {
		if (chestFacing()) return;
		super.turnTo(from, to);
	}

	public void hideMimic(Char ch){
		int stealth = ch instanceof Mimic ? ((Mimic) ch).stealthLevel() : -1;
		if (stealth >= OriginiumIngot.STEALTH_NO_ANIM)          play(advancedHiding);
		else if (stealth >= OriginiumIngot.STEALTH_CHEST_ART)   play(stealthHiding);
		else if (stealth >= 0)                                  play(borderHiding);
		else                                                    play(hiding);
		visibleOutOfFOV = stealth >= 0;
		if (chestFacing()) { flipHorizontal = false; updateFrame(); }
		hideSleep();
	}

	@Override
	public void play(Animation anim) {
		super.play(anim);
		if (!isHiding(anim)){
			visibleOutOfFOV = false;
		}
	}

	private boolean isHiding(Animation anim){
		return anim != null && (anim == hiding || anim == borderHiding || anim == stealthHiding || anim == advancedHiding);
	}

	@Override
	public void showSleep() {
		if (isHiding(curAnim)){
			return;
		}
		super.showSleep();
	}

	public static class Golden extends MimicSprite{
		@Override
		protected int texOffset() {
			return 30;
		}
	}

	public static class Crystal extends MimicSprite{
		@Override
		protected int texOffset() {
			return 60;
		}
	}

	//placeholder art: dark-tinted base mimic, nearly transparent while hiding
	public static class DuckLord extends MimicSprite{
		@Override
		public void resetColor() {
			super.resetColor();
			tint(0x2A1A40, 0.6f);
			if (advancedHiding != null && curAnim == advancedHiding){
				alpha(0.2f);
			}
		}

		@Override
		public void play(Animation anim) {
			boolean wasHiding = advancedHiding != null && curAnim == advancedHiding;
			super.play(anim);
			if (wasHiding != (anim == advancedHiding)) resetColor();
		}
	}

}
