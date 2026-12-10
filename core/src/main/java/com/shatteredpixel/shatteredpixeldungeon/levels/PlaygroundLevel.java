package com.shatteredpixel.shatteredpixeldungeon.levels;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Alchemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Blob;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.WaterOfAdvanceguard;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.WaterOfAwareness;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.WaterOfHealth;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.WaterOfTransmutation;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.WellWater;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.MobRotation;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.IronKey;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfRegrowth;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.LevelTransition;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.AlarmTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.BlazingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.BurningTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.ChillingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.ConfusionTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.CorrosionTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.CursingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.DisarmingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.DisintegrationTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.DistortionTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.ExplosiveTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.FlashingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.FlockTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.FrostTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GeyserTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GrimTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GrippingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GuardianTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.HallucinationTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.OblivionTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.OozeTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.OriginiumTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.PitfallTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.PoisonDartTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.RockfallTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.ShockingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.StormTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.SummoningTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.TeleportationTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.TenguDartTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.ToxicTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.Trap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.WarpingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.WeakeningTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.WornDartTrap;
import com.shatteredpixel.shatteredpixeldungeon.plants.BlandfruitBush;
import com.shatteredpixel.shatteredpixeldungeon.plants.Blindweed;
import com.shatteredpixel.shatteredpixeldungeon.plants.Dreamfoil;
import com.shatteredpixel.shatteredpixeldungeon.plants.Earthroot;
import com.shatteredpixel.shatteredpixeldungeon.plants.Fadeleaf;
import com.shatteredpixel.shatteredpixeldungeon.plants.Firebloom;
import com.shatteredpixel.shatteredpixeldungeon.plants.Icecap;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.plants.Rotberry;
import com.shatteredpixel.shatteredpixeldungeon.plants.Sorrowmoss;
import com.shatteredpixel.shatteredpixeldungeon.plants.Starflower;
import com.shatteredpixel.shatteredpixeldungeon.plants.Stormvine;
import com.shatteredpixel.shatteredpixeldungeon.plants.Sungrass;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.watabou.utils.DeviceCompat;
import com.watabou.utils.Reflection;

// Debug playground test level at depth 0 branch 0 (release builds fall back to a 3x3 escape room).
public class PlaygroundLevel extends Level {

	{
		color1 = 0x48763c;
		color2 = 0x59994a;
	}

	private static final String[] LAYOUT = {
			"#########################################",
			"#...#...#...#...#...#...#...#...#...#...#",
			"#.Y.#.Y.#.Y.#.Y.#.Y.#.Y.#.Y.#.Y.#.Y.#.Y.#",
			"#...#...#...#...#...#...#...#...#...#...#",
			"##+###+###+###+###+###+###+###+###+###+##",
			"#.......................................#",
			"#..X..X..X..X..X..X..X..X..X..X..X......#",
			"#.......................................#",
			"#..X..X..X..X..X..X..X..X..X..X..X......#",
			"#.......................................#",
			"#..X........x........x........x......g..#",
			"#.......................................#",
			"#d####+#############+#############+####d#",
			"#...........#.p.............#...........#",
			"#..@.....>..#.p.p.p.p.p.p.p.#.W..W..W..W#",
			"#...........#...............#...........#",
			"#.....G.....+.p.p.p.p.p.p.p.+...........#",
			"#...........#...............#.E...A...P.#",
			"#BBBB.......#;;;;;;;\"\"\"\"^^^^#...........#",
			"#...........#;;;;;;;\"\"\"\"^^^^#...........#",
			"######+#############+#############+######",
			"#.****...T....#.........................#",
			"#.~~~~..:::.t.#.........................#",
			"#.~~~~..:::...#.........................#",
			"#.............#.........................#",
			"#d#+##L##S##=##.........................#",
			"#.............#.........................#",
			"#.^^^^..\"\"\"\"\".#.........................#",
			"#.^^^^..\"\"\"\"\".#.........................#",
			"#.............+.........................#",
			"#.'''''''''''.#.........................#",
			"#.............#.........................#",
			"#.,,,,,,,,,,,.#.........................#",
			"#.............#.........................#",
			"#########################################"
	};

	// local-effect traps, open gallery
	private static final Class<?>[] TRAPS = {
			AlarmTrap.class,
			BurningTrap.class,
			ChillingTrap.class,
			CursingTrap.class,
			DisarmingTrap.class,
			DisintegrationTrap.class,
			ExplosiveTrap.class,
			FlashingTrap.class,
			GrimTrap.class,
			GrippingTrap.class,
			GuardianTrap.class,
			HallucinationTrap.class,
			OblivionTrap.class,
			OozeTrap.class,
			OriginiumTrap.class,
			PitfallTrap.class,
			PoisonDartTrap.class,
			ShockingTrap.class,
			TeleportationTrap.class,
			TenguDartTrap.class,
			WarpingTrap.class,
			WeakeningTrap.class,
			WornDartTrap.class
	};

	// gas / radius-2 / summoning traps, one sealed booth each
	private static final Class<?>[] BOOTH_TRAPS = {
			BlazingTrap.class,
			ConfusionTrap.class,
			CorrosionTrap.class,
			DistortionTrap.class,
			FlockTrap.class,
			FrostTrap.class,
			RockfallTrap.class,
			StormTrap.class,
			SummoningTrap.class,
			ToxicTrap.class
	};

	private static final Class<?>[] SECRET_TRAPS = {
			ShockingTrap.class,
			ChillingTrap.class,
			AlarmTrap.class
	};

	private static final Class<?>[] PLANTS = {
			BlandfruitBush.Seed.class,
			Blindweed.Seed.class,
			Dreamfoil.Seed.class,
			Earthroot.Seed.class,
			Fadeleaf.Seed.class,
			Firebloom.Seed.class,
			Icecap.Seed.class,
			Rotberry.Seed.class,
			Sorrowmoss.Seed.class,
			Starflower.Seed.class,
			Stormvine.Seed.class,
			Sungrass.Seed.class,
			Swiftthistle.Seed.class,
			WandOfRegrowth.Seedpod.Seed.class,
			WandOfRegrowth.Dewcatcher.Seed.class
	};

	private static final Class<?>[] WELLS = {
			WaterOfHealth.class,
			WaterOfAwareness.class,
			WaterOfTransmutation.class,
			WaterOfAdvanceguard.class
	};

	@Override
	public String tilesTex() {
		return Assets.Environment.TILES_SEWERS;
	}

	@Override
	public String waterTex() {
		return Assets.Environment.WATER_SEWERS;
	}

	@Override
	protected boolean build() {
		if (DeviceCompat.isDebug()) {
			return buildPlayground();
		} else {
			return buildFallback();
		}
	}

	private boolean buildFallback() {
		setSize(5, 5);

		for (int y = 1; y <= 3; y++) {
			for (int x = 1; x <= 3; x++) {
				map[x + y * width()] = Terrain.EMPTY;
			}
		}

		exit = 2 + 1 * width();
		map[exit] = Terrain.EXIT;
		entrance = 2 + 2 * width();

		return true;
	}

	private boolean buildPlayground() {
		setSize(41, 35);

		int trapIdx = 0;
		int boothTrapIdx = 0;
		int secretTrapIdx = 0;
		int plantIdx = 0;
		int wellIdx = 0;

		for (int y = 0; y < LAYOUT.length; y++) {
			String row = LAYOUT[y];
			for (int x = 0; x < row.length(); x++) {
				int cell = x + y * width();
				char ch = row.charAt(x);
				switch (ch) {
					case '#':
						map[cell] = Terrain.WALL;
						break;
					case 'd':
						map[cell] = Terrain.WALL_DECO;
						break;
					case '.':
						map[cell] = Terrain.EMPTY;
						break;
					case ',':
						map[cell] = Terrain.EMPTY_SP;
						break;
					case '\'':
						map[cell] = Terrain.EMPTY_DECO;
						break;
					case '"':
						map[cell] = Terrain.GRASS;
						break;
					case '^':
						map[cell] = Terrain.HIGH_GRASS;
						break;
					case ';':
						map[cell] = Terrain.FURROWED_GRASS;
						break;
					case '~':
						map[cell] = Terrain.WATER;
						break;
					case ':':
						map[cell] = Terrain.CHASM;
						break;
					case '*':
						map[cell] = Terrain.EMBERS;
						break;
					case '+':
						map[cell] = Terrain.DOOR;
						break;
					case 'L':
						map[cell] = Terrain.LOCKED_DOOR;
						break;
					case 'S':
						map[cell] = Terrain.SECRET_DOOR;
						break;
					case '=':
						map[cell] = Terrain.BARRICADE;
						break;
					case 'B':
						map[cell] = Terrain.BOOKSHELF;
						break;
					case 'T':
						map[cell] = Terrain.STATUE;
						break;
					case 't':
						map[cell] = Terrain.STATUE_SP;
						break;
					case 'P':
						map[cell] = Terrain.PEDESTAL;
						break;
					case 'G':
						map[cell] = Terrain.SIGN;
						break;
					case 'A':
						map[cell] = Terrain.ALCHEMY;
						Blob.seed(cell, 1, Alchemy.class, this);
						break;
					case 'W':
						map[cell] = Terrain.WELL;
						if (wellIdx < WELLS.length) {
							WellWater.seed(cell, 1, WELLS[wellIdx++].asSubclass(WellWater.class), this);
						}
						break;
					case 'E':
						map[cell] = Terrain.EMPTY_WELL;
						break;
					case '>':
						map[cell] = Terrain.EXIT;
						exit = cell;
						break;
					case '@':
						map[cell] = Terrain.EMPTY_SP;
						entrance = cell;
						break;
					case 'X':
						map[cell] = Terrain.TRAP;
						if (trapIdx < TRAPS.length) {
							Trap trap = Reflection.newInstance(TRAPS[trapIdx++].asSubclass(Trap.class));
							if (trap != null) {
								setTrap(trap.reveal(), cell);
							}
						}
						break;
					case 'g':
						//geyser waters (and erases traps) within 2 cells, so it sits apart from the gallery
						map[cell] = Terrain.TRAP;
						setTrap(new GeyserTrap().reveal(), cell);
						break;
					case 'Y':
						map[cell] = Terrain.TRAP;
						if (boothTrapIdx < BOOTH_TRAPS.length) {
							Trap trap = Reflection.newInstance(BOOTH_TRAPS[boothTrapIdx++].asSubclass(Trap.class));
							if (trap != null) {
								setTrap(trap.reveal(), cell);
							}
						}
						break;
					case 'x':
						map[cell] = Terrain.SECRET_TRAP;
						if (secretTrapIdx < SECRET_TRAPS.length) {
							Trap trap = Reflection.newInstance(SECRET_TRAPS[secretTrapIdx++].asSubclass(Trap.class));
							if (trap != null) {
								setTrap(trap.hide(), cell);
							}
						}
						break;
					case 'p':
						map[cell] = Terrain.EMPTY;
						if (plantIdx < PLANTS.length) {
							Plant.Seed seed = Reflection.newInstance(PLANTS[plantIdx++].asSubclass(Plant.Seed.class));
							if (seed != null) {
								plant(seed, cell);
							}
						}
						break;
					default:
						throw new IllegalStateException("Unknown PlaygroundLevel tile '" + ch + "' at (" + x + ", " + y + ")");
				}
			}
		}

		return true;
	}

	@Override
	protected void syncTransitionsFromFields() {
		transitions.clear();
		transitions.add(new LevelTransition(this, exit,
				LevelTransition.Type.REGULAR_EXIT, 1, 0, LevelTransition.Type.BRANCH_EXIT));
	}

	@Override
	public Mob createMob() {
		return Reflection.newInstance(MobRotation.getMobRotation(1).get(0));
	}

	@Override
	protected void createMobs() {
	}

	@Override
	public Actor addRespawner() {
		return null;
	}

	@Override
	protected void createItems() {
		if (DeviceCompat.isDebug()) {
			drop(new IronKey(Dungeon.depth), 6 + 24 * width());
		}
	}

	@Override
	public int randomRespawnCell(Char ch) {
		return entrance;
	}

}
