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

		hiding = new Animation( 8, true );
		hiding.frames( frames, 0+c, 0+c, 0+c, 0+c, 0+c,0+c, 0+c, 0+c, 0+c, 0+c,0+c, 0+c, 0+c, 0+c, 0+c, 0+c, 0+c, 0+c,0+c, 0+c, 0+c, 0+c, 0+c,0+c, 0+c, 0+c, 0+c, 0+c,0+c, 0+c, 0+c, 0+c, 0+c, 0+c, 0+c, 0+c, 0+c, 0+c,0+c, 0+c, 0+c, 0+c, 0+c, 1+c, 2+c, 3+c, 4+c, 5+c, 1+c);

		advancedHiding = new Animation( 1, true );
		advancedHiding.frames( frames, 0+c );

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
	
	@Override
	public void linkVisuals(Char ch) {
		super.linkVisuals(ch);
		if (ch.alignment == Char.Alignment.NEUTRAL) {
			hideMimic(ch);
		}
	}

	public void hideMimic(Char ch){
		int stealth = ch instanceof Mimic ? ((Mimic) ch).stealthLevel() : -1;
		play(stealth >= OriginiumIngot.STEALTH_NO_ANIM ? advancedHiding : hiding);
		visibleOutOfFOV = stealth >= 0;
		hideSleep();
	}

	@Override
	public void play(Animation anim) {
		super.play(anim);
		if (anim != hiding && anim != advancedHiding){
			visibleOutOfFOV = false;
		}
	}

	@Override
	public void showSleep() {
		if (curAnim == hiding || curAnim == advancedHiding){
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
