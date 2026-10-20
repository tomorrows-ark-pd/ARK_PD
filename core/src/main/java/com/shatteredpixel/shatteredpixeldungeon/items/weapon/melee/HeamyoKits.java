package com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.ArmorUpKit;
import com.shatteredpixel.shatteredpixeldungeon.items.Bonk;
import com.shatteredpixel.shatteredpixeldungeon.items.DewVial;
import com.shatteredpixel.shatteredpixeldungeon.items.Dewdrop;
import com.shatteredpixel.shatteredpixeldungeon.items.EnergyCrystal;
import com.shatteredpixel.shatteredpixeldungeon.items.Honeypot;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.TomeOfMastery;
import com.shatteredpixel.shatteredpixeldungeon.items.Torch;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.*;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.*;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK3.*;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.LeatherArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Multiplicity;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.AntiMagic;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Camouflage;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Repulsion;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Stone;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Swiftness;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Viscosity;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.AlchemistsToolkit;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.AlchemyKit;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Catastrofe;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CloakOfShadows;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.EtherealChains;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.HornOfPlenty;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.LloydsBeacon;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.SealOfLight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.WoundsofWar;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.ShrapnelBomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.cooking.NotBarFood;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.AlchemicalCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfInvisibility;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLevitation;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLiquidFlame;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfMindVision;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfParalyticGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.CausticBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfDragonsBlood;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfIcyTouch;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfMight;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfShielding;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.GooBlob;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.MetalShard;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEnergy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfMight;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfSharpshooting;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfTenacity;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfMirrorImage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRecharging;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTransmutation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfAntiMagic;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfDivination;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfEnchantment;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfPassage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfPolymorph;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfSacrifice;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.Alchemize;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.ArcaneCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.BeaconOfReturning;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.CurseInfusion;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.OathofFire;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.ReclaimTrap;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.WildEnergy;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAdvanceguard;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAggression;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfDisarming;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfFlock;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfIntuition;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfBlastWave;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfCorruption;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFireblast;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLightning;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLivingEarth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfMagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfRegrowth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfTransfusion;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfWarding;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wrench;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.SP.StaffOfMudrock;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.SP.StaffOfTime;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Chilling;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Corrupting;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Elastic;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Shocking;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Vampiric;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.HeavyBoomerang;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Kunai;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.NormalMagazine;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingKnife;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.Dart;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.DisplacingDart;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.PoisonDart;
import com.shatteredpixel.shatteredpixeldungeon.plants.Earthroot;
import com.shatteredpixel.shatteredpixeldungeon.plants.Fadeleaf;
import com.shatteredpixel.shatteredpixeldungeon.plants.Sungrass;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;

// Playtest kits from docs/0.5.5-playtest-checklist.md §17, granted via Heamyo
public class HeamyoKits {

    public static final String[] NAMES = {
            "연금 (ALCHEMY)",
            "버프 (BUFFS)",
            "장비 (EQUIP)",
            "아티팩트/소모품 (ARTIFACTS)",
            "스킬북 (SKILLS)",
            "다이브 (DIVE)"
    };

    public static void give(Hero hero, int kit) {
        switch (kit) {
            case 0: alchemy(hero); break;
            case 1: buffs(hero); break;
            case 2: equip(hero); break;
            case 3: artifacts(hero); break;
            case 4: skills(hero); break;
            case 5: dive(hero); break;
            default: return;
        }
        GLog.p("kit given: " + NAMES[kit]);
    }

    private static void alchemy(Hero hero) {
        Dungeon.energy += 100;
        Dungeon.gold += 9999;
        Dungeon.level.drop(new EnergyCrystal(20), hero.pos).sprite.drop();

        add(hero, new AlchemistsToolkit());
        add(hero, new AlchemistsToolkit().upgrade(8));
        add(hero, new Alchemize(), 5);
        add(hero, new ArcaneCatalyst(), 5);
        add(hero, new AlchemicalCatalyst(), 3);
        add(hero, new PotionOfFrost(), 2);
        add(hero, new PotionOfHealing(), 3);
        add(hero, new PotionOfLevitation(), 1);
        add(hero, new ScrollOfTeleportation(), 1);
        add(hero, new ScrollOfIdentify(), 2);
        add(hero, new ScrollOfRemoveCurse(), 1);
        add(hero, new Sungrass.Seed(), 6);
        add(hero, new StoneOfIntuition(), 2);
        add(hero, new GooBlob(), 1);
        add(hero, new MetalShard(), 1);
        add(hero, new NormalMagazine(), 1);
        add(hero, new RingOfEnergy().upgrade(3));
        add(hero, new Dagger());
        add(hero, new Sword());

        // known-cursed, unknown-curse and unidentified gear for the alchemy curse filter
        Item cursedSword = new Longsword();
        cursedSword.cursed = cursedSword.cursedKnown = true;
        addRaw(hero, cursedSword);
        addRaw(hero, new Longsword());
        addRaw(hero, new WandOfMagicMissile());
    }

    private static void buffs(Hero hero) {
        add(hero, new PotionOfLiquidFlame(), 2);
        add(hero, new PotionOfFrost(), 2);
        add(hero, new PotionOfToxicGas(), 2);
        add(hero, new PotionOfParalyticGas(), 2);
        add(hero, new PotionOfInvisibility(), 2);
        add(hero, new PotionOfLevitation(), 2);
        add(hero, new PotionOfHaste(), 2);
        add(hero, new PotionOfMindVision(), 2);
        add(hero, new PotionOfShielding(), 2);
        add(hero, new ElixirOfDragonsBlood(), 1);
        add(hero, new ElixirOfIcyTouch(), 1);
        add(hero, new ElixirOfMight(), 1);
        add(hero, new ScrollOfAntiMagic(), 2);
        add(hero, new NotBarFood(), 1);
        add(hero, new Swiftthistle.Seed(), 2);
        add(hero, new Earthroot.Seed(), 2);
        add(hero, new WildEnergy(), 2);
        add(hero, new OathofFire(), 1);
        add(hero, new Bonk(), 1);
        add(hero, new StoneOfAggression(), 1);
        add(hero, new Torch(), 1);
        add(hero, new RingOfMight().upgrade(3));
        add(hero, new WandOfFrost());
        add(hero, new TimekeepersHourglass().upgrade(5));
        add(hero, new CloakOfShadows());
        add(hero, new TalismanOfForesight());
    }

    private static void equip(Hero hero) {
        add(hero, armor(new PlateArmor(), new Viscosity()));
        add(hero, armor(new PlateArmor(), new Stone()));
        add(hero, armor(new PlateArmor(), new Repulsion()));
        add(hero, armor(new PlateArmor(), new Camouflage()));
        add(hero, armor(new PlateArmor(), new AntiMagic()));
        add(hero, armor(new PlateArmor(), new Swiftness()));
        add(hero, cursed(new LeatherArmor().inscribe(new Multiplicity())));
        add(hero, new ArmorUpKit());

        add(hero, new Sword().enchant(new Chilling()));
        add(hero, new Sword().enchant(new Corrupting()));
        add(hero, new Sword().enchant(new Shocking()));
        add(hero, new Sword().enchant(new Vampiric()));
        add(hero, new Sword().enchant(new Elastic()));
        add(hero, new Echeveria());
        add(hero, new Suffering());
        add(hero, new Gluttony());
        add(hero, new PatriotSpear());
        add(hero, new Crossbow());
        add(hero, new MagesStaff());

        add(hero, new PoisonDart(), 10);
        add(hero, new Dart(), 10);
        add(hero, new DisplacingDart(), 5);
        add(hero, new ThrowingKnife(), 5);
        add(hero, new Kunai(), 5);
        add(hero, new HeavyBoomerang());

        Item sharpshooting = new RingOfSharpshooting().degrade(3);
        sharpshooting.cursed = true;
        add(hero, sharpshooting);
        add(hero, new RingOfTenacity());

        add(hero, new WandOfBlastWave().upgrade(3));
        add(hero, new WandOfFireblast().upgrade(5));
        add(hero, new WandOfRegrowth().upgrade(5));
        add(hero, new WandOfLightning());
        add(hero, new WandOfLivingEarth());
        add(hero, new WandOfTransfusion());
        add(hero, new WandOfWarding().upgrade(3));
        add(hero, new WandOfCorruption().upgrade(5));
        add(hero, new StaffOfMudrock());
        add(hero, new StaffOfTime());
        add(hero, new CurseInfusion(), 2);
    }

    private static void artifacts(Hero hero) {
        add(hero, new DriedRose().upgrade(10));
        add(hero, new DriedRose.Petal(), 10);
        add(hero, new EtherealChains().upgrade(5));
        add(hero, cursed(new HornOfPlenty()));
        add(hero, new AlchemyKit());
        add(hero, cursed(new SealOfLight()));
        add(hero, cursed(new WoundsofWar()));
        add(hero, cursed(new Catastrofe()));
        add(hero, new Wrench());
        add(hero, new LloydsBeacon());

        add(hero, new ScrollOfTransmutation(), 5);
        addRaw(hero, new ScrollOfEnchantment().quantity(4));
        add(hero, new ScrollOfDivination(), 1);
        add(hero, new ScrollOfMirrorImage(), 10);
        add(hero, new ScrollOfSacrifice(), 1);
        add(hero, new ScrollOfPassage(), 3);
        add(hero, new ScrollOfPolymorph(), 2);
        add(hero, new ScrollOfRecharging(), 3);
        add(hero, new BeaconOfReturning(), 3);
        add(hero, new StoneOfAdvanceguard(), 1);
        add(hero, new StoneOfFlock(), 3);
        add(hero, new StoneOfDisarming(), 2);
        add(hero, new Fadeleaf.Seed(), 5);
        add(hero, new Honeypot(), 3);
        add(hero, new CausticBrew(), 1);
        add(hero, new ShrapnelBomb(), 2);
        add(hero, new Bomb(), 2);
        add(hero, new ReclaimTrap(), 2);
        add(hero, new DewVial());

        for (int i = 0; i < 3; i++) {
            Dungeon.level.drop(new Dewdrop(), hero.pos).sprite.drop();
        }
    }

    private static void skills(Hero hero) {
        Item[] books = {
                new BookCamouflage(), new BookChainHook(), new BookCrimsonCutter(), new BookExecutionMode(),
                new BookFate(), new BookFierceGlare(), new BookFoodPrep(), new BookHikari(), new BookHotBlade(),
                new BookLive(), new BookPhantomMirror(), new BookPowerfulStrike(), new BookShinkageryu(),
                new BookSoul(), new BookSpreadSpores(), new BookTacticalChanting(), new BookThoughts(),
                new BookWhispers(), new Bookpanorama(), new BookWolfSpirit(),
                new BookBenasProtracto(), new BookChargingPS(), new BookCoverSmoke(), new BookDawn(),
                new BookDeepHealing(), new BookDreamland(), new BookEmergencyDefibrillator(), new BookFlashShield(),
                new BookGenesis(), new BookJackinthebox(), new BookLandingStrike(), new BookMentalBurst(),
                new BookNervous(), new BookNeverBackDown(), new BookPredators(), new BookReflow(),
                new BookRockfailHammer(), new Bookancientkin(), new BookSpikes(), new BookWolfPack(),
                new BookEveryone(), new BookNigetRaid(), new BookSBurst(), new BookShadowAssault(),
                new BookSharpness(), new BookSoaringFeather(), new BookSun(), new BookTerminationT(),
                new BookTrueSilverSlash(), new BookYourWish()
        };
        for (Item book : books) {
            add(hero, book);
        }
        add(hero, new TomeOfMastery(), 2);
    }

    private static void dive(Hero hero) {
        add(hero, new PotionOfLevitation(), 5);
        add(hero, new PotionOfMindVision(), 5);
        add(hero, new PotionOfHaste(), 3);
        add(hero, new ScrollOfTeleportation(), 10);
        add(hero, new PlateArmor().upgrade(8));
        add(hero, new Greatsword().upgrade(8));
    }

    private static Item armor(Armor armor, Armor.Glyph glyph) {
        return armor.inscribe(glyph).upgrade(3);
    }

    private static Item cursed(Item item) {
        item.cursed = item.cursedKnown = true;
        return item;
    }

    private static void add(Hero hero, Item item, int quantity) {
        add(hero, item.quantity(quantity));
    }

    private static void add(Hero hero, Item item) {
        addRaw(hero, item.identify());
    }

    // skips identify, for tests that need unknown items
    private static void addRaw(Hero hero, Item item) {
        if (!item.collect()) {
            Dungeon.level.drop(item, hero.pos).sprite.drop();
        }
    }
}
