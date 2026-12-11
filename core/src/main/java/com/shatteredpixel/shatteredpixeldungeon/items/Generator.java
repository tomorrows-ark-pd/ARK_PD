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

package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.Gunaccessories.Accessories;
import com.shatteredpixel.shatteredpixeldungeon.items.Gunaccessories.C_Mag;
import com.shatteredpixel.shatteredpixeldungeon.items.Gunaccessories.DotSight;
import com.shatteredpixel.shatteredpixeldungeon.items.Gunaccessories.GunScope;
import com.shatteredpixel.shatteredpixeldungeon.items.Gunaccessories.GunScope_II;
import com.shatteredpixel.shatteredpixeldungeon.items.Gunaccessories.Ironsight;
import com.shatteredpixel.shatteredpixeldungeon.items.Gunaccessories.Muzzlebrake;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookCamouflage;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookChainHook;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookCrimsonCutter;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookFate;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookFierceGlare;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookFoodPrep;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookHotBlade;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookLive;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookPhantomMirror;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookShinkageryu;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookSoul;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookSpreadSpores;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.BookWolfSpirit;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK1.Bookpanorama;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookBenasProtracto;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookChargingPS;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookCoverSmoke;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookDeepHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookDreamland;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookFlashShield;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookJackinthebox;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookLandingStrike;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookNeverBackDown;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookPredators;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookRockfailHammer;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.BookSpikes;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK2.Bookancientkin;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK3.BookEveryone;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK3.BookSharpness;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK3.BookTerminationT;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SK3.BookTrueSilverSlash;
import com.shatteredpixel.shatteredpixeldungeon.items.Skill.SkillBook;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClothArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.LeatherArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.MailArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ScaleArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.AlchemistsToolkit;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.AlchemyKit;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CapeOfThorns;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.ChaliceOfBlood;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CloakOfShadows;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CustomeSet;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.EtherealChains;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.HornOfPlenty;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.IsekaiItem;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Catastrofe;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.LloydsBeacon;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.MasterThievesArmband;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.SandalsOfNature;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.SealOfLight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.UnstableSpellbook;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.WoundsofWar;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MysteryMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Pasty;
import com.shatteredpixel.shatteredpixeldungeon.items.food.ingredients.Ingredients;
import com.shatteredpixel.shatteredpixeldungeon.items.food.ingredients.Potato;
import com.shatteredpixel.shatteredpixeldungeon.items.food.ingredients.Salt;
import com.shatteredpixel.shatteredpixeldungeon.items.food.ingredients.SugarFlower;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfExperience;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfInvisibility;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLevitation;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLiquidFlame;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfMindVision;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfParalyticGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfPurity;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.BlizzardBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.Brew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.Elixir;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.Spell;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.CausticBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.InfernalBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.ShockingBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfAquaticRejuvenation;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfArcaneArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfDragonsBlood;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfHoneyedHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfIcyTouch;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfMight;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfToxicEssence;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirsOfIronSkin;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirsOfSoulBreak;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirsOfSoulProtection;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.ExoticPotion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfAdrenalineSurge;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfCleansing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfCorrosiveGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfDragonsBreath;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfEarthenArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfHolyFuror;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfMagicalSight;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfShielding;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfShroudingFog;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfSnapFreeze;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfStamina;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfStormClouds;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfAccuracy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfAmplified;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfAssassin;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfCommand;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfDominate;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfElements;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEnergy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEvasion;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfForce;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfFuror;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfMight;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfMistress;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfSharpshooting;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfSunLight;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfTenacity;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfWealth;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfLullaby;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfMagicMapping;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfMirrorImage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRecharging;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRetribution;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTerror;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTransmutation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfWarp;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ExoticScroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfAffection;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfAntiMagic;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfDivination;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfDominate;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfEnchantment;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfMysticalEnergy;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfPassage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfPetrification;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfPolymorph;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfPrismaticImage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfPsionicBlast;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfSacrifice;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.Runestone;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAdvanceguard;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAffection;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAggression;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAugmentation;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfBlast;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfBlink;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfClairvoyance;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfDeepenedSleep;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfDisarming;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfEnchantment;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfFlock;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfIntuition;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfShock;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.SuperAdvanceguard;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Trinket;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrinketCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfBlastWave;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfCorrosion;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfCorruption;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfDisintegration;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFireblast;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfHallucination;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLightning;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLivingEarth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfMagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfPrismaticLight;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfRegrowth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfSilence;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfTransfusion;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfWarding;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.AssassinsBlade;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.BattleAxe;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Beowulf;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.C1_9mm;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Cassidy;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Castlebreaker;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.CrabGun;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Crossbow;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.DP27;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Dagger;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Decapitator;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.DeepAbyss;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Destreza;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Dirk;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.DivineAvatar;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.EX42;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Echeveria;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Flag;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.FlameKatana;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.FlametailSword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.FolkSong;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Gauntlet;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Gloves;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Greatshield;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Greatsword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Halberd;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.HandAxe;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.KRISSVector;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.KazemaruWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Laevateinn;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.LoneJourney;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Longsword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.M1887;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.M870;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MagesStaff;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MetallicUnion;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MidnightSword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.NEARL_AXE;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Naginata;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Ots03;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Pkp;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.R4C;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.RadiantSpear;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.RoundShield;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.RunicBlade;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG_CQB;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SHISHIOH;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Sai;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Scythe;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.ShadowFirmament;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Shortsword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Sig553;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SnowHunter;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Spear;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Suffering;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Sword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SwordofArtorius;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.ThermiteBlade;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Usg;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.WarJournalist;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.WintersScar;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.WornShortsword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Bolas;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Firesteel;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.FishingSpear;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ForceCube;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.HeavyBoomerang;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Javelin;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Kunai;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.LightKnife;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.NormalMagazine;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.PurgatoryKnife;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Ragesawblade;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Shuriken;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingClub;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingHammer;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingKnife;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingSpear;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingStone;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Thunderbolt;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Tomahawk;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Trident;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.UpMagazine;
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
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.GoldenChalice;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.KingsArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.HalfRefinedDiamond;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.AntiqueCoins;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.GaulMantle;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.CursedWarChronicles;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.SiracusanWrath;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.BlackTulip;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.DamagedCylinder;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.LeithanienSceptre;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.OriginiumIngot;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ThornRing;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.UrsusScimitar;
import com.watabou.utils.Bundle;
import com.watabou.utils.GameMath;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class Generator {

    public enum Category {
        TRINKET(0, 0, Trinket.class),

        WEAPON(2, 2, MeleeWeapon.class),
        WEP_T1(0, 0, MeleeWeapon.class),
        WEP_T2(0, 0, MeleeWeapon.class),
        WEP_T3(0, 0, MeleeWeapon.class),
        WEP_T4(0, 0, MeleeWeapon.class),
        WEP_T5(0, 0, MeleeWeapon.class),

        ARMOR(2, 1, Armor.class),

        MISSILE(1, 2, MissileWeapon.class),
        MIS_T1(0, 0, MissileWeapon.class),
        MIS_T2(0, 0, MissileWeapon.class),
        MIS_T3(0, 0, MissileWeapon.class),
        MIS_T4(0, 0, MissileWeapon.class),
        MIS_T5(0, 0, MissileWeapon.class),

        WAND(1, 1, Wand.class),
        RING(1, 0, Ring.class),
        ARTIFACT(0, 1, Artifact.class),

        FOOD(0, 0, Food.class),

        POTION(8, 8, Potion.class),
        SEED(1, 1, Plant.Seed.class),

        SCROLL(8, 8, Scroll.class),
        STONE(1, 1, Runestone.class),

        GOLD(10, 10, Gold.class),
        SKL_T1(0, 0, SkillBook.class),
        SKL_T2(0, 0, SkillBook.class),
        SKL_T3(0, 0, SkillBook.class),
        SKL_RND(0, 0, SkillBook.class),

        ACCESSORIES(0, 0, Accessories.class),

        N_INGREDINETS(0, 0, Ingredients.class),

        EXOTIC_SCROLL(0, 0, ExoticScroll.class),
        EXOTIC_POTION(0, 0, ExoticPotion.class),
        ELIXIR_BREW(0, 0, Potion.class);

        public Class<?>[] classes;

        //some item types use a deck-based system, where the probs decrement as items are picked
        // until they are all 0, and then they reset. Those generator classes should define
        // defaultProbs. If defaultProbs is null then a deck system isn't used.
        //Artifacts in particular don't reset, no duplicates!
        public float[] probs;
        public float[] defaultProbs = null;

        //some item types have two decks and swap between them
        // this enforces more consistency while still allowing for better precision
        public float[] defaultProbs2 = null;
        public boolean using2ndProbs = false;
        //but in such cases we still need a reference to the full deck in case of non-deck generation
        public float[] defaultProbsTotal = null;

        //These variables are used as a part of the deck system, to ensure that drops are consistent
        // regardless of when they occur (either as part of seeded levelgen, or random item drops)
        public Long seed = null;
        public int dropped = 0;

        //game has two decks of 35 items for overall category probs
        //one deck has a ring and extra armor, the other has an artifact and extra thrown weapon
        public float firstProb;
        public float secondProb;
        public Class<? extends Item> superClass;

        private Category(float firstProb, float secondProb, Class<? extends Item> superClass) {
            this.firstProb = firstProb;
            this.secondProb = secondProb;
            this.superClass = superClass;
        }

        //some generator categories can have ordering within that category as well
        // note that sub category ordering doesn't need to always include items that belong
        // to that categories superclass, e.g. bombs are ordered within thrown weapons
        private static HashMap<Class, ArrayList<Class>> subOrderings = new HashMap<>();
        static {
            subOrderings.put(MissileWeapon.class, new ArrayList<>(Arrays.asList(MissileWeapon.class, Bomb.class)));
            subOrderings.put(Potion.class, new ArrayList<>(Arrays.asList(DewVial.class, Potion.class, ExoticPotion.class, Brew.class, Elixir.class)));
            subOrderings.put(Scroll.class, new ArrayList<>(Arrays.asList(Scroll.class, ExoticScroll.class, Spell.class)));
            subOrderings.put(Trinket.class, new ArrayList<>(Arrays.asList(Trinket.class, TrinketCatalyst.class)));
        }

        //first matching category wins (mod categories after GOLD reuse earlier superclasses), last matching sub-order within it
        public static int order(Item item) {
            for (int i = 0; i < values().length; i++) {
                ArrayList<Class> subOrdering = subOrderings.get(values()[i].superClass);
                if (subOrdering != null) {
                    int subResult = -1;
                    for (int j = 0; j < subOrdering.size(); j++) {
                        if (subOrdering.get(j).isInstance(item)) subResult = j;
                    }
                    if (subResult != -1) return i * 100 + subResult;
                } else if (values()[i].superClass.isInstance(item)) {
                    return i * 100;
                }
            }

            //items without a category-defined order are sorted based on the spritesheet; bags stay last
            return item instanceof Bag ? Integer.MAX_VALUE - 1000 : Short.MAX_VALUE + item.image();
        }

        static {
            //Originium Ingot, Ursus Scimitar and Leithanien Sceptre join once their systems exist (trinkets_plan.md)
            TRINKET.classes = new Class<?>[]{
                    GoldenChalice.class,
                    KingsArmor.class,
                    HalfRefinedDiamond.class,
                    AntiqueCoins.class,
                    GaulMantle.class,
                    CursedWarChronicles.class,
                    SiracusanWrath.class,
                    BlackTulip.class,
                    DamagedCylinder.class,
                    ThornRing.class,
                    OriginiumIngot.class,
                    UrsusScimitar.class,
                    LeithanienSceptre.class,
            };
            TRINKET.defaultProbs = new float[]{ 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 };
            TRINKET.probs = TRINKET.defaultProbs.clone();

            GOLD.classes = new Class<?>[]{
                    Gold.class};
            GOLD.probs = new float[]{1};

            POTION.classes = new Class<?>[]{
                    PotionOfStrength.class, //2 drop every chapter, see Dungeon.posNeeded()
                    PotionOfHealing.class,
                    PotionOfMindVision.class,
                    PotionOfFrost.class,
                    PotionOfLiquidFlame.class,
                    PotionOfToxicGas.class,
                    PotionOfHaste.class,
                    PotionOfInvisibility.class,
                    PotionOfLevitation.class,
                    PotionOfParalyticGas.class,
                    PotionOfPurity.class,
                    PotionOfExperience.class};
            POTION.defaultProbs  = new float[]{0, 3, 2, 1, 2, 1, 1, 1, 1, 1, 1, 1};
            POTION.defaultProbs2 = new float[]{0, 3, 2, 2, 1, 2, 1, 1, 1, 1, 1, 0};
            POTION.probs = POTION.defaultProbs.clone();

            SEED.classes = new Class<?>[]{
                    Rotberry.Seed.class, //quest item
                    Sungrass.Seed.class,
                    Fadeleaf.Seed.class,
                    Icecap.Seed.class,
                    Firebloom.Seed.class,
                    Sorrowmoss.Seed.class,
                    Swiftthistle.Seed.class,
                    Blindweed.Seed.class,
                    Stormvine.Seed.class,
                    Earthroot.Seed.class,
                    Dreamfoil.Seed.class,
                    Starflower.Seed.class};
            SEED.defaultProbs = new float[]{0, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 2};
            SEED.probs = SEED.defaultProbs.clone();

            SCROLL.classes = new Class<?>[]{
                    ScrollOfUpgrade.class, //3 drop every chapter, see Dungeon.souNeeded()
                    ScrollOfIdentify.class,
                    ScrollOfRemoveCurse.class,
                    ScrollOfMirrorImage.class,
                    ScrollOfRecharging.class,
                    ScrollOfTeleportation.class,
                    ScrollOfLullaby.class,
                    ScrollOfMagicMapping.class,
                    ScrollOfRage.class,
                    ScrollOfRetribution.class,
                    ScrollOfTerror.class,
                    ScrollOfTransmutation.class,
                    ScrollOfWarp.class
            };
            SCROLL.defaultProbs  = new float[]{0, 3, 2, 1, 2, 1, 1, 1, 1, 1, 1, 1, 0};
            SCROLL.defaultProbs2 = new float[]{0, 3, 2, 2, 1, 2, 1, 1, 1, 1, 1, 0, 0};
            SCROLL.probs = SCROLL.defaultProbs.clone();

            STONE.classes = new Class<?>[]{
                    StoneOfEnchantment.class,   //1 is guaranteed to drop on floors 6-19
                    StoneOfIntuition.class,     //1 additional stone is also dropped on floors 1-3
                    StoneOfDisarming.class,
                    StoneOfFlock.class,
                    StoneOfShock.class,
                    StoneOfBlink.class,
                    StoneOfDeepenedSleep.class,
                    StoneOfClairvoyance.class,
                    StoneOfAggression.class,
                    StoneOfBlast.class,
                    StoneOfAffection.class,
                    StoneOfAugmentation.class, //1 is sold in each shop
                    StoneOfAdvanceguard.class, //quest/event drop only, never randomly rolled
                    SuperAdvanceguard.class    //quest/event drop only, never randomly rolled
            };
            STONE.defaultProbs = new float[]{1, 33, 33, 33, 33, 33, 33, 33, 33, 33, 33, 0, 0, 0};
            STONE.probs = STONE.defaultProbs.clone();

            WAND.classes = new Class<?>[]{
                    WandOfMagicMissile.class,
                    WandOfLightning.class,
                    WandOfDisintegration.class,
                    WandOfFireblast.class,
                    WandOfCorrosion.class,
                    WandOfBlastWave.class,
                    WandOfLivingEarth.class,
                    WandOfFrost.class,
                    WandOfPrismaticLight.class,
                    WandOfWarding.class,
                    WandOfTransfusion.class,
                    WandOfCorruption.class,
                    WandOfRegrowth.class,
                    WandOfSilence.class,
                    WandOfHealing.class,
                    WandOfHallucination.class};
            WAND.defaultProbs = new float[]{3, 4, 4, 4, 3, 3, 3, 3, 3, 3, 3, 3, 2, 3, 2, 3};
            WAND.probs = WAND.defaultProbs.clone();

            //see generator.randomWeapon
            WEAPON.classes = new Class<?>[]{};
            WEAPON.probs = new float[]{};

            WEP_T1.classes = new Class<?>[]{
                    WornShortsword.class,
                    Gloves.class,
                    Dagger.class,
                    MagesStaff.class,
                    EX42.class,
                    NEARL_AXE.class
            };
            WEP_T1.defaultProbs = new float[]{1, 1, 1, 0, 1, 1};
            WEP_T1.probs = WEP_T1.defaultProbs.clone();

            WEP_T2.classes = new Class<?>[]{
                    Shortsword.class,
                    HandAxe.class,
                    Spear.class,
                    Dirk.class,
                    MidnightSword.class,
                    Halberd.class,
                    FlameKatana.class,
                    Usg.class,
                    Cassidy.class
            };
            WEP_T2.defaultProbs = new float[]{4, 5, 4, 4, 4, 5, 3, 4, 3};
            WEP_T2.probs = WEP_T2.defaultProbs.clone();

            WEP_T3.classes = new Class<?>[]{
                    Sword.class,
                    ThermiteBlade.class,
                    Castlebreaker.class,
                    RoundShield.class,
                    Sai.class,
                    Destreza.class,
                    SHISHIOH.class,
                    Flag.class,
                    Sig553.class,
                    C1_9mm.class
            };
            WEP_T3.defaultProbs = new float[]{5, 5, 5, 4, 4, 4, 4, 4, 3, 3};
            WEP_T3.probs = WEP_T3.defaultProbs.clone();

            WEP_T4.classes = new Class<?>[]{
                    Longsword.class,
                    BattleAxe.class,
                    RunicBlade.class,
                    AssassinsBlade.class,
                    Crossbow.class,
                    M1887.class,
                    Naginata.class,
                    Scythe.class,
                    FolkSong.class,
                    CrabGun.class,
                    SnowHunter.class,
                    FlametailSword.class,
                    MetallicUnion.class,
                    WarJournalist.class,
                    KazemaruWeapon.class,
                    Beowulf.class,
                    SG_CQB.class,
                    DP27.class,
                    Ots03.class
            };
            WEP_T4.defaultProbs = new float[]{4, 5, 4, 4, 3, 4, 4, 4, 3, 3, 2, 4, 2, 3, 4, 4, 4, 3, 3};
            WEP_T4.probs = WEP_T4.defaultProbs.clone();

            WEP_T5.classes = new Class<?>[]{
                    Greatsword.class,
                    Laevateinn.class,
                    ShadowFirmament.class,
                    DeepAbyss.class,
                    Greatshield.class,
                    Gauntlet.class,
                    Decapitator.class,
                    WintersScar.class,
                    SwordofArtorius.class,
                    DivineAvatar.class,
                    R4C.class,
                    Pkp.class,
                    RadiantSpear.class,
                    KRISSVector.class,
                    LoneJourney.class,
                    Echeveria.class,
                    Suffering.class,
                    M870.class
            };
            WEP_T5.defaultProbs = new float[]{4, 3, 3, 4, 4, 4, 4, 3, 3, 4, 4, 4, 3, 3, 3, 3, 3, 3};
            WEP_T5.probs = WEP_T5.defaultProbs.clone();

            //see Generator.randomArmor
            ARMOR.classes = new Class<?>[]{
                    ClothArmor.class,
                    LeatherArmor.class,
                    MailArmor.class,
                    ScaleArmor.class,
                    PlateArmor.class};
            ARMOR.probs = new float[]{0, 0, 0, 0, 0};

            //see Generator.randomMissile
            MISSILE.classes = new Class<?>[]{};
            MISSILE.probs = new float[]{};

            MIS_T1.classes = new Class<?>[]{
                    ThrowingStone.class,
                    LightKnife.class,
                    Firesteel.class,      //crafted-only, never randomly rolled
                    PurgatoryKnife.class, //crafted-only, never randomly rolled
                    ThrowingKnife.class   //crafted-only, never randomly rolled
            };
            MIS_T1.defaultProbs = new float[]{6, 5, 0, 0, 0};
            MIS_T1.probs = MIS_T1.defaultProbs.clone();

            MIS_T2.classes = new Class<?>[]{
                    FishingSpear.class,
                    ThrowingClub.class,
                    Shuriken.class
            };
            MIS_T2.defaultProbs = new float[]{6, 5, 4};
            MIS_T2.probs = MIS_T2.defaultProbs.clone();

            MIS_T3.classes = new Class<?>[]{
                    ThrowingSpear.class,
                    Kunai.class,
                    Bolas.class,
                    NormalMagazine.class, //crafted-only, never randomly rolled
                    Ragesawblade.class,   //crafted-only, never randomly rolled
                    Thunderbolt.class     //crafted-only, never randomly rolled
            };
            MIS_T3.defaultProbs = new float[]{6, 5, 4, 0, 0, 0};
            MIS_T3.probs = MIS_T3.defaultProbs.clone();

            MIS_T4.classes = new Class<?>[]{
                    Javelin.class,
                    Tomahawk.class,
                    HeavyBoomerang.class,
                    UpMagazine.class       //crafted-only, never randomly rolled
            };
            MIS_T4.defaultProbs = new float[]{6, 5, 4, 0};
            MIS_T4.probs = MIS_T4.defaultProbs.clone();

            MIS_T5.classes = new Class<?>[]{
                    Trident.class,
                    ThrowingHammer.class,
                    ForceCube.class
            };
            MIS_T5.defaultProbs = new float[]{6, 5, 4};
            MIS_T5.probs = MIS_T5.defaultProbs.clone();

            FOOD.classes = new Class<?>[]{
                    Food.class,
                    Pasty.class,
                    MysteryMeat.class};
            FOOD.defaultProbs = new float[]{4, 1, 0};
            FOOD.probs = FOOD.defaultProbs.clone();

            RING.classes = new Class<?>[]{
                    RingOfAccuracy.class,
                    RingOfEvasion.class,
                    RingOfElements.class,
                    RingOfForce.class,
                    RingOfFuror.class,
                    RingOfHaste.class,
                    RingOfEnergy.class,
                    RingOfMight.class,
                    RingOfSharpshooting.class,
                    RingOfTenacity.class,
                    RingOfWealth.class,
                    RingOfSunLight.class,
                    RingOfAmplified.class,
                    RingOfDominate.class,
                    RingOfAssassin.class,
                    RingOfMistress.class,
                    RingOfCommand.class
            };
            RING.defaultProbs = new float[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
            RING.probs = RING.defaultProbs.clone();

            ARTIFACT.classes = new Class<?>[]{
                    CapeOfThorns.class,
                    ChaliceOfBlood.class,
                    CloakOfShadows.class,
                    HornOfPlenty.class,
                    MasterThievesArmband.class,
                    SandalsOfNature.class,
                    TalismanOfForesight.class,
                    TimekeepersHourglass.class,
                    UnstableSpellbook.class,
                    AlchemistsToolkit.class,
                    DriedRose.class,
                    LloydsBeacon.class,
                    EtherealChains.class,
                    CustomeSet.class,
                    AlchemyKit.class,
                    IsekaiItem.class,
                    WoundsofWar.class,
                    SealOfLight.class,
                    Catastrofe.class
            };
            ARTIFACT.defaultProbs = new float[]{0, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 0, 0};
            ARTIFACT.probs = ARTIFACT.defaultProbs.clone();

            SKL_T1.classes = new Class<?>[]{
                    BookFate.class,
                    Bookpanorama.class,
                    BookFoodPrep.class,
                    BookChainHook.class,
                    BookCrimsonCutter.class,
                    BookShinkageryu.class,
                    BookFierceGlare.class,
                    BookCamouflage.class,
                    BookWolfSpirit.class,
                    BookHotBlade.class,
                    BookSpreadSpores.class,
                    BookPhantomMirror.class,
                    BookLive.class,
                    BookSoul.class
            };
            SKL_T1.probs = new float[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};

            SKL_T2.classes = new Class<?>[]{
                    BookJackinthebox.class,
                    BookRockfailHammer.class,
                    BookChargingPS.class,
                    BookNeverBackDown.class,
                    BookCoverSmoke.class,
                    BookBenasProtracto.class,
                    Bookancientkin.class,
                    BookFlashShield.class,
                    BookLandingStrike.class,
                    BookDreamland.class,
                    BookDeepHealing.class,
                    BookSpikes.class,
                    BookPredators.class
            };
            SKL_T2.probs = new float[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};

            SKL_T3.classes = new Class<?>[]{
                    BookTrueSilverSlash.class,
                    BookTerminationT.class,
                    BookEveryone.class,
                    BookSharpness.class
            };
            SKL_T3.probs = new float[]{1, 1, 1, 1};


            SKL_RND.classes = new Class<?>[]{
                    BookFate.class, Bookpanorama.class, BookFoodPrep.class,
                    BookChainHook.class, BookCrimsonCutter.class, BookShinkageryu.class, BookFierceGlare.class,
                    BookCamouflage.class, BookWolfSpirit.class, BookHotBlade.class, BookSpreadSpores.class,
                    BookPhantomMirror.class, BookLive.class, BookSoul.class,

                    BookJackinthebox.class, BookRockfailHammer.class, BookChargingPS.class,
                    BookNeverBackDown.class, BookCoverSmoke.class, BookBenasProtracto.class, Bookancientkin.class,
                    BookLandingStrike.class, BookFlashShield.class, BookDreamland.class, BookDeepHealing.class, BookSpikes.class,
                    BookPredators.class,

                    BookTrueSilverSlash.class, BookTerminationT.class, BookEveryone.class, BookSharpness.class
            };
            SKL_RND.probs = new float[]{
                    4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4,
                    3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3,
                    3, 3, 3, 3
            };

            ACCESSORIES.classes = new Class<?>[]{
                    Ironsight.class,
                    DotSight.class,
                    Muzzlebrake.class,
                    GunScope.class,
                    GunScope_II.class,
                    C_Mag.class
            };
            ACCESSORIES.probs = new float[]{2, 3, 2, 2, 1, 2};


            N_INGREDINETS.classes = new Class<?>[]{
                    SugarFlower.class,
                    Salt.class,
                    Potato.class
            };
            N_INGREDINETS.probs = new float[]{1, 1, 1};

            EXOTIC_SCROLL.classes = new Class<?>[]{
                    ScrollOfAffection.class,
                    ScrollOfAntiMagic.class,
                    ScrollOfDivination.class,
                    ScrollOfDominate.class,
                    ScrollOfEnchantment.class,
                    ScrollOfForesight.class,
                    ScrollOfMysticalEnergy.class,
                    ScrollOfPassage.class,
                    ScrollOfPetrification.class,
                    ScrollOfPolymorph.class,
                    ScrollOfPrismaticImage.class,
                    ScrollOfPsionicBlast.class,
                    ScrollOfSacrifice.class};
            EXOTIC_SCROLL.probs = new float[]{1, 1, 1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1};

            EXOTIC_POTION.classes = new Class<?>[]{
                    PotionOfAdrenalineSurge.class,
                    PotionOfCleansing.class,
                    PotionOfCorrosiveGas.class,
                    PotionOfDragonsBreath.class,
                    PotionOfEarthenArmor.class,
                    PotionOfHolyFuror.class,
                    PotionOfMagicalSight.class,
                    PotionOfShielding.class,
                    PotionOfShroudingFog.class,
                    PotionOfSnapFreeze.class,
                    PotionOfStamina.class,
                    PotionOfStormClouds.class};
            EXOTIC_POTION.probs = new float[]{0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};

            ELIXIR_BREW.classes = new Class<?>[]{
                    ElixirOfAquaticRejuvenation.class,
                    ElixirOfArcaneArmor.class,
                    ElixirOfDragonsBlood.class,
                    ElixirOfHoneyedHealing.class,
                    ElixirOfIcyTouch.class,
                    ElixirOfMight.class,
                    ElixirOfToxicEssence.class,
                    ElixirsOfIronSkin.class,
                    ElixirsOfSoulBreak.class,
                    ElixirsOfSoulProtection.class,
                    BlizzardBrew.class,
                    CausticBrew.class,
                    InfernalBrew.class,
                    ShockingBrew.class};
            ELIXIR_BREW.probs = new float[]{1, 1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1};

            for (Category cat : Category.values()) {
                if (cat.defaultProbs2 != null) {
                    cat.defaultProbsTotal = new float[cat.defaultProbs.length];
                    for (int i = 0; i < cat.defaultProbs.length; i++) {
                        cat.defaultProbsTotal[i] = cat.defaultProbs[i] + cat.defaultProbs2[i];
                    }
                }
            }
        }
    }

    private static final float[][] floorSetTierProbs = new float[][]{
            {0, 75, 20, 4, 1},
            {0, 25, 50, 20, 5},
            {0, 0, 40, 50, 10},
            {0, 0, 20, 40, 40},
            {0, 0, 0, 20, 80}
    };

    private static boolean usingFirstDeck = false;
    private static HashMap<Category, Float> defaultCatProbs = new LinkedHashMap<>();
    private static HashMap<Category, Float> categoryProbs = new LinkedHashMap<>();

    public static void fullReset() {
        usingFirstDeck = Random.Int(2) == 0;
        generalReset();
        for (Category cat : Category.values()) {
            cat.using2ndProbs = cat.defaultProbs2 != null && Random.Int(2) == 0;
            reset(cat);
            if (cat.defaultProbs != null) {
                cat.seed = Random.Long();
                cat.dropped = 0;
            }
        }
    }

    public static void generalReset() {
        for (Category cat : Category.values()) {
            categoryProbs.put(cat, usingFirstDeck ? cat.firstProb : cat.secondProb);
            defaultCatProbs.put(cat, cat.firstProb + cat.secondProb);
        }
    }

    public static void reset(Category cat) {
        if (cat.defaultProbs != null) {
            if (cat.defaultProbs2 != null) {
                cat.using2ndProbs = !cat.using2ndProbs;
                cat.probs = cat.using2ndProbs ? cat.defaultProbs2.clone() : cat.defaultProbs.clone();
            } else {
                cat.probs = cat.defaultProbs.clone();
            }
        }
    }

    //reverts changes to drop chances generates by this item
    //equivalent of shuffling the card back into the deck, does not preserve order!
    public static void undoDrop(Item item) {
        undoDrop(item.getClass());
    }

    public static void undoDrop(Class cls) {
        for (Category cat : Category.values()) {
            if (cls.isAssignableFrom(cat.superClass)) {
                if (cat.defaultProbs == null) continue;
                for (int i = 0; i < cat.classes.length; i++) {
                    if (cls == cat.classes[i]) {
                        cat.probs[i]++;
                    }
                }
            }
        }
    }

    public static Item random() {
        Category cat = Random.chances(categoryProbs);
        if (cat == null) {
            usingFirstDeck = !usingFirstDeck;
            generalReset();
            cat = Random.chances(categoryProbs);
        }
        categoryProbs.put(cat, categoryProbs.get(cat) - 1);

        if (cat == Category.SEED) {
            //We specifically use defaults for seeds here because, unlike other item categories
            // their predominant source of drops is grass, not levelgen. This way the majority
            // of seed drops still use a deck, but the few that are spawned by levelgen are consistent
            return randomUsingDefaults(cat);
        } else {
            return random(cat);
        }
    }

    public static Item randomUsingDefaults() {
        return randomUsingDefaults(Random.chances(defaultCatProbs));
    }

    public static Item random(Category cat) {
        switch (cat) {
            case ARMOR:
                return randomArmor();
            case WEAPON:
                return randomWeapon();
            case MISSILE:
                return randomMissile();
            case ARTIFACT:
                Item item = randomArtifact();
                //if we're out of artifacts, return a ring instead.
                //do not use decks for that ring, as the # of artifacts genned can vary by gameplay
                return item != null ? item : randomUsingDefaults(Category.RING);
            default:
                if (cat.defaultProbs != null && cat.seed != null) {
                    Random.pushGenerator(cat.seed);
                    for (int i = 0; i < cat.dropped; i++) Random.Long();
                }

                int i = Random.chances(DropTable.mask(cat, cat.probs));
                if (i == -1) {
                    reset(cat);
                    i = Random.chances(DropTable.mask(cat, cat.probs));
                    if (i == -1) i = Random.chances(cat.probs); //backstop: degrade to vanilla rather than crash
                }
                if (cat.defaultProbs != null) cat.probs[i]--;
                Class<?> itemCls = cat.classes[i];

                if (cat.defaultProbs != null && cat.seed != null) {
                    Random.popGenerator();
                    cat.dropped++;
                }

                return ((Item) Reflection.newInstance(itemCls)).random();
        }
    }

    //overrides any deck systems and always uses default probs
    // except for artifacts, which must always use a deck
    public static Item randomUsingDefaults(Category cat) {
        if (cat == Category.WEAPON) {
            return randomWeapon(true);
        } else if (cat == Category.MISSILE) {
            return randomMissile(true);
        } else if (cat.defaultProbs == null || cat == Category.ARTIFACT) {
            return random(cat);
        } else {
            return ((Item) Reflection.newInstance(randomClassUsingDefaults(cat))).random();
        }
    }

    //default-probs class roll with the DropTable mask, for rerolls that build the item themselves (e.g. same-tier transmutation)
    public static Class<?> randomClassUsingDefaults(Category cat) {
        float[] probs = cat.defaultProbsTotal != null ? cat.defaultProbsTotal
                : cat.defaultProbs != null ? cat.defaultProbs : cat.probs;
        int i = Random.chances(DropTable.mask(cat, probs));
        if (i == -1) i = Random.chances(probs); //backstop: degrade to vanilla rather than crash
        return cat.classes[i];
    }

    public static Item random(Class<? extends Item> cl) {
        return Reflection.newInstance(cl).random();
    }

    public static Armor randomArmor() {
        return randomArmor(Dungeon.depth / 5);
    }

    public static Armor randomArmor(int floorSet) {

        floorSet = (int) GameMath.gate(0, floorSet, floorSetTierProbs.length - 1);

        Armor a = (Armor) Reflection.newInstance(Category.ARMOR.classes[Random.chances(floorSetTierProbs[floorSet])]);
        a.random();
        return a;
    }

    public static final Category[] wepTiers = new Category[]{
            Category.WEP_T1,
            Category.WEP_T2,
            Category.WEP_T3,
            Category.WEP_T4,
            Category.WEP_T5
    };

    public static MeleeWeapon randomWeapon() {
        return randomWeapon(Dungeon.depth / 5);
    }

    public static MeleeWeapon randomWeapon(int floorSet) {
        return randomWeapon(floorSet, false);
    }

    public static MeleeWeapon randomWeapon(boolean useDefaults) {
        return randomWeapon(Dungeon.depth / 5, useDefaults);
    }

    public static MeleeWeapon randomWeapon(int floorSet, boolean useDefaults) {

        floorSet = (int) GameMath.gate(0, floorSet, floorSetTierProbs.length - 1);

        MeleeWeapon w;
        if (useDefaults) {
            w = (MeleeWeapon) randomUsingDefaults(wepTiers[Random.chances(floorSetTierProbs[floorSet])]);
        } else {
            w = (MeleeWeapon) random(wepTiers[Random.chances(floorSetTierProbs[floorSet])]);
        }
        return w;
    }

    public static final Category[] misTiers = new Category[]{
            Category.MIS_T1,
            Category.MIS_T2,
            Category.MIS_T3,
            Category.MIS_T4,
            Category.MIS_T5
    };

    public static MissileWeapon randomMissile() {
        return randomMissile(Dungeon.depth / 5);
    }

    public static MissileWeapon randomMissile(int floorSet) {
        return randomMissile(floorSet, false);
    }

    public static MissileWeapon randomMissile(boolean useDefaults) {
        return randomMissile(Dungeon.depth / 5, useDefaults);
    }

    public static MissileWeapon randomMissile(int floorSet, boolean useDefaults) {

        floorSet = (int) GameMath.gate(0, floorSet, floorSetTierProbs.length - 1);

        MissileWeapon w;
        if (useDefaults) {
            w = (MissileWeapon) randomUsingDefaults(misTiers[Random.chances(floorSetTierProbs[floorSet])]);
        } else {
            w = (MissileWeapon) random(misTiers[Random.chances(floorSetTierProbs[floorSet])]);
        }
        return w;
    }

    //enforces uniqueness of artifacts throughout a run.
    public static Artifact randomArtifact() {

        Category cat = Category.ARTIFACT;

        if (cat.defaultProbs != null && cat.seed != null) {
            Random.pushGenerator(cat.seed);
            for (int i = 0; i < cat.dropped; i++) Random.Long();
        }

        int i = Random.chances(cat.probs);

        if (cat.defaultProbs != null && cat.seed != null) {
            Random.popGenerator();
            cat.dropped++;
        }

        //if no artifacts are left, return null
        if (i == -1) {
            return null;
        }

        cat.probs[i]--;
        return (Artifact) Reflection.newInstance((Class<? extends Artifact>) cat.classes[i]).random();

    }

    public static boolean removeArtifact(Class<? extends Artifact> artifact) {
        Category cat = Category.ARTIFACT;
        for (int i = 0; i < cat.classes.length; i++) {
            if (cat.classes[i].equals(artifact) && cat.probs[i] > 0) {
                cat.probs[i] = 0;
                return true;
            }
        }
        return false;
    }

    private static final String FIRST_DECK = "first_deck";
    private static final String GENERAL_PROBS = "general_probs";
    private static final String CATEGORY_PROBS = "_probs";
    private static final String CATEGORY_USING_PROBS2 = "_using_probs2";
    private static final String CATEGORY_SEED = "_seed";
    private static final String CATEGORY_DROPPED = "_dropped";

    public static void storeInBundle(Bundle bundle) {
        bundle.put(FIRST_DECK, usingFirstDeck);

        Float[] genProbs = categoryProbs.values().toArray(new Float[0]);
        float[] storeProbs = new float[genProbs.length];
        for (int i = 0; i < storeProbs.length; i++) {
            storeProbs[i] = genProbs[i];
        }
        bundle.put(GENERAL_PROBS, storeProbs);

        for (Category cat : Category.values()) {
            if (cat.defaultProbs == null) continue;

            bundle.put(cat.name().toLowerCase() + CATEGORY_PROBS, cat.probs);

            if (cat.defaultProbs2 != null) {
                bundle.put(cat.name().toLowerCase() + CATEGORY_USING_PROBS2, cat.using2ndProbs);
            }

            if (cat.seed != null) {
                bundle.put(cat.name().toLowerCase() + CATEGORY_SEED, cat.seed);
                bundle.put(cat.name().toLowerCase() + CATEGORY_DROPPED, cat.dropped);
            }
        }
    }

    public static void restoreFromBundle(Bundle bundle) {
        fullReset();

        usingFirstDeck = bundle.getBoolean(FIRST_DECK);

        //pre-v780 saves hold one 70-item general deck; it runs out, then the 2x35 decks take over
        if (bundle.contains(GENERAL_PROBS)) {
            float[] probs = bundle.getFloatArray(GENERAL_PROBS);
            if (probs.length == Category.values().length) { //cross-version saves fall back to defaults
                for (int i = 0; i < probs.length; i++) {
                    categoryProbs.put(Category.values()[i], probs[i]);
                }
            }
        }

        for (Category cat : Category.values()) {
            if (bundle.contains(cat.name().toLowerCase() + CATEGORY_PROBS)) {
                float[] probs = bundle.getFloatArray(cat.name().toLowerCase() + CATEGORY_PROBS);
                if (cat.defaultProbs != null && probs.length == cat.defaultProbs.length) {
                    cat.probs = probs;
                }
                if (bundle.contains(cat.name().toLowerCase() + CATEGORY_USING_PROBS2)) {
                    cat.using2ndProbs = bundle.getBoolean(cat.name().toLowerCase() + CATEGORY_USING_PROBS2);
                } else {
                    cat.using2ndProbs = false;
                }
                if (bundle.contains(cat.name().toLowerCase() + CATEGORY_SEED)) {
                    cat.seed = bundle.getLong(cat.name().toLowerCase() + CATEGORY_SEED);
                    cat.dropped = bundle.getInt(cat.name().toLowerCase() + CATEGORY_DROPPED);
                }
            }
        }

        //pre-0.8.1
        if (bundle.contains("spawned_artifacts")) {
            for (Class<? extends Artifact> artifact : bundle.getClassArray("spawned_artifacts")) {
                Category cat = Category.ARTIFACT;
                for (int i = 0; i < cat.classes.length; i++) {
                    if (cat.classes[i].equals(artifact)) {
                        cat.probs[i] = 0;
                    }
                }
            }
        }

    }
}
