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


package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corruption;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Terror;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.ui.TargetHealthIndicator;
import com.watabou.utils.Bundle;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.OriginiumIngot;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Door;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.MimicSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;

//upstream EbonyMimic: near-invisible mimic, only spawns with the Originium Ingot trinket
public class DuckLord extends Mimic {

	{
		spriteClass = MimicSprite.DuckLord.class;

		FLEEING = new Fleeing();
	}

	//game turns out of the hero's sight before it looks for a new hiding spot
	public static final int HIDE_DELAY = 5;
	private static final int HIDE_RANGE = 8;
	private static final float RUN_SPEED = 2.5f;

	private final AiState SNEAKING = new Sneaking();
	private float lastSeen = 0;
	private int hideCell = -1;

	//items, the stairs, grass and other non-plain floor it can blend into
	public static boolean isHideCell( int cell ){
		Heap heap = Dungeon.level.heaps.get(cell);
		if (heap != null) return heap.type == Heap.Type.HEAP;
		if (!Dungeon.level.passable[cell] || Dungeon.level.avoid[cell] || Dungeon.level.traps.get(cell) != null) return false;
		switch (Dungeon.level.map[cell]){
			case Terrain.GRASS: case Terrain.HIGH_GRASS: case Terrain.FURROWED_GRASS:
			case Terrain.EMBERS: case Terrain.EMPTY_DECO: case Terrain.EMPTY_SP: case Terrain.WATER:
			case Terrain.ENTRANCE: case Terrain.EXIT:
				return true;
			default:
				return false;
		}
	}

	private int findHideCell(){
		PathFinder.buildDistanceMap(pos, Dungeon.level.passable, HIDE_RANGE);
		int best = -1;
		for (int i = 0; i < PathFinder.distance.length; i++){
			if (PathFinder.distance[i] > HIDE_RANGE || Dungeon.level.heroFOV[i] || !isHideCell(i)) continue;
			if (i != pos && Actor.findChar(i) != null) continue;
			if (best == -1 || PathFinder.distance[i] < PathFinder.distance[best]
					|| (PathFinder.distance[i] == PathFinder.distance[best] && Random.Int(2) == 0)){
				best = i;
			}
		}
		return best;
	}

	private boolean canRehide(){
		if (alignment != Alignment.ENEMY || !isAlive()) return false;
		for (Buff b : buffs()){
			if (b.type == Buff.buffType.NEGATIVE) return false;
		}
		return true;
	}

	private void rehide(){
		alignment = Alignment.NEUTRAL;
		state = PASSIVE;
		enemySeen = false;
		hideCell = -1;
		if (sprite instanceof MimicSprite) ((MimicSprite) sprite).hideMimic(this);
		if (TargetHealthIndicator.instance != null && TargetHealthIndicator.instance.target() == this){
			TargetHealthIndicator.instance.target(null);
		}
	}

	@Override
	protected boolean act() {
		if (alignment == Alignment.ENEMY && state != PASSIVE){
			if (Dungeon.level.heroFOV[pos]){
				lastSeen = Actor.now();
				hideCell = -1;
				if (state == WANDERING || state == SNEAKING) state = FLEEING;
			} else if (state != SNEAKING && Actor.now() - lastSeen >= HIDE_DELAY && canRehide()){
				hideCell = findHideCell();
				if (hideCell != -1) state = SNEAKING;
			}
		}
		return super.act();
	}

	@Override
	public float speed() {
		return alignment == Alignment.NEUTRAL ? super.speed() : super.speed() * RUN_SPEED;
	}

	@Override
	public int attackProc(Char enemy, int damage) {
		//one hit, then run
		if (alignment == Alignment.ENEMY && state == HUNTING) state = FLEEING;
		return super.attackProc(enemy, damage);
	}

	@Override
	public String name() {
		if (alignment == Alignment.NEUTRAL){
			return Messages.get(this, "hidden_name");
		} else {
			return super.name();
		}
	}

	@Override
	public String description() {
		if (alignment == Alignment.NEUTRAL){
			return Messages.get(this, "hidden_desc");
		} else {
			return super.description();
		}
	}

	@Override
	public int stealthLevel() {
		return OriginiumIngot.STEALTH_NO_HINT;
	}

	@Override
	public void stopHiding(){
		state = FLEEING;
		lastSeen = Actor.now();
		hideCell = -1;
		if (sprite != null) sprite.idle();
		enemy = Dungeon.hero;
		target = Dungeon.hero.pos;
		if (Actor.chars().contains(this) && Dungeon.level.heroFOV[pos]) {
			enemySeen = true;
			GLog.w(Messages.get(this, "reveal") );
			CellEmitter.get(pos).burst(Speck.factory(Speck.STAR), 10);
			Sample.INSTANCE.play(Assets.Sounds.MIMIC, 1, 0.85f);
		}
		if (Actor.chars().contains(this) && Dungeon.level.map[pos] == Terrain.DOOR){
			Door.enter( pos );
		}
	}

	@Override
	public int damageRoll() {
		if (alignment == Alignment.NEUTRAL){
			return Math.round(super.damageRoll()*2f);
		} else {
			return super.damageRoll();
		}
	}

	@Override
	protected void generatePrize() {
		super.generatePrize();
		Item extra = Generator.randomUsingDefaults();
		if (extra != null) items.add(extra);

		//all gear is uncursed and at least +1
		for (Item i : items){
			if (i instanceof EquipableItem || i instanceof Wand){
				i.cursed = false;
				i.cursedKnown = true;
				if (i instanceof Weapon && ((Weapon) i).hasCurseEnchant()){
					((Weapon) i).enchant(null);
				}
				if (i instanceof Armor && ((Armor) i).hasCurseGlyph()){
					((Armor) i).inscribe(null);
				}
				if (!(i instanceof Artifact) && i.level() == 0){
					i.upgrade();
				}
			}
		}
	}

	private class Fleeing extends Mob.Fleeing {
		@Override
		protected void nowhereToRun() {
			//cornered in sight: strike back once, attackProc sends it running again
			if (buff(Terror.class) == null && buff(Corruption.class) == null && Dungeon.level.heroFOV[pos]) {
				state = HUNTING;
			} else {
				super.nowhereToRun();
			}
		}
	}

	//walks unseen to hideCell, then hides there again
	private class Sneaking implements AiState {
		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			enemySeen = enemyInFOV;
			if (hideCell == -1 || Dungeon.level.heroFOV[hideCell] || (hideCell != pos && Actor.findChar(hideCell) != null)){
				hideCell = findHideCell();
			}
			if (hideCell == -1){
				state = FLEEING;
				spend(TICK);
				return true;
			}
			if (hideCell == pos){
				rehide();
				spend(TICK);
				return true;
			}
			int oldPos = pos;
			if (getCloser(hideCell)){
				spend(1 / speed());
				return moveSprite(oldPos, pos);
			}
			hideCell = -1;
			spend(TICK);
			return true;
		}
	}

	private static final String LAST_SEEN = "last_seen";
	private static final String HIDE_CELL = "hide_cell";

	@Override
	public void storeInBundle(Bundle bundle) {
		boolean sneaking = state == SNEAKING;
		if (sneaking) state = WANDERING;
		super.storeInBundle(bundle);
		if (sneaking) state = SNEAKING;
		bundle.put(LAST_SEEN, lastSeen);
		bundle.put(HIDE_CELL, sneaking ? hideCell : -1);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		lastSeen = bundle.getFloat(LAST_SEEN);
		hideCell = bundle.contains(HIDE_CELL) ? bundle.getInt(HIDE_CELL) : -1;
		//Mob doesn't save custom states, so sneaking resumes from the saved hide cell
		if (hideCell != -1 && alignment == Alignment.ENEMY) state = SNEAKING;
	}
}
