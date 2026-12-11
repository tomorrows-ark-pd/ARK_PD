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

package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.WelcomeScene;
import com.watabou.noosa.Game;
import com.watabou.noosa.audio.Music;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.PlatformSupport;

public class TomorrowRogueNight extends Game {

    //variable constants for specific older versions of shattered, used for data conversion
    //versions older than v0.7.5e are no longer supported, and data from them is ignored
    public static final int v0_5_0_b4 = 583;
    public static final int v0_5_0_b5 = 600;
    public static final int v0_5_0_b5_hotfix = 602;
    public static final int v0_5_0_b5_hotfix2 = 603;
    public static final int v0_5_0 = 627;
    public static final int v0_5_1 = 644;
    public static final int v0_5_2 = 676;
    public static final int v0_5_2a = 677;
    public static final int v0_5_2b = 678;
    public static final int v0_5_3 = 713;
    public static final int v0_5_4 = 742;
    public static final int v0_5_5 = 785;

    public TomorrowRogueNight(PlatformSupport platform) {
        super(sceneClass == null ? WelcomeScene.class : sceneClass, platform);

        //0.5.5: upstream v3.3 rename
        com.watabou.utils.Bundle.addAlias(
                com.shatteredpixel.shatteredpixeldungeon.items.keys.WornKey.class,
                "com.shatteredpixel.shatteredpixeldungeon.items.keys.SkeletonKey");

        //v0.8.0
        com.watabou.utils.Bundle.addAlias(
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.ArmoredBrute.class,
                "com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Shielded");
        com.watabou.utils.Bundle.addAlias(
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.DM100.class,
                "com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Shaman");
        com.watabou.utils.Bundle.addAlias(
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Elemental.FireElemental.class,
                "com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Elemental");
        com.watabou.utils.Bundle.addAlias(
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Elemental.NewbornFireElemental.class,
                "com.shatteredpixel.shatteredpixeldungeon.actors.mobs.NewbornElemental");

        //v0.5.5: old Yog removed; its stored Bestiary entries resolve to Mob (not listed) and are skipped
        com.watabou.utils.Bundle.addAlias(
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob.class,
                "com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Yog");
        com.watabou.utils.Bundle.addAlias(
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob.class,
                "com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Yog$Larva");

        //v0.5.5: NewTengu -> Tengu, NewDM300 -> DM300 (matches upstream v0.9.3 names)
        String mobs = "com.shatteredpixel.shatteredpixeldungeon.actors.mobs.";
        Class<?>[] renamedBosses = {
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu.BombAbility.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu.BombAbility.BombItem.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu.FireAbility.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu.FireAbility.FireBlob.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu.ShockerAbility.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu.ShockerAbility.ShockerBlob.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu.ShockerAbility.ShockerItem.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu.WMine.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu.WMine.BombItem.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.DM300.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.DM300.FallingRockBuff.class
        };
        for (Class<?> cl : renamedBosses) {
            String oldName = cl.getName().replace(mobs + "Tengu", mobs + "NewTengu").replace(mobs + "DM300", mobs + "NewDM300");
            com.watabou.utils.Bundle.addAlias(cl, oldName);
        }
    }

    @Override
    public void create() {
        super.create();

        updateSystemUI();
        SPDAction.loadBindings();

        Music.INSTANCE.enable(SPDSettings.music());
        Music.INSTANCE.volume(SPDSettings.musicVol() * SPDSettings.musicVol() / 100f);
        Sample.INSTANCE.enable(SPDSettings.soundFx());
        Sample.INSTANCE.volume(SPDSettings.SFXVol() * SPDSettings.SFXVol() / 100f);

        Sample.INSTANCE.load(Assets.Sounds.all);

    }

    public static void switchNoFade(Class<? extends PixelScene> c) {
        switchNoFade(c, null);
    }

    public static void switchNoFade(Class<? extends PixelScene> c, SceneChangeCallback callback) {
        PixelScene.noFade = true;
        switchScene(c, callback);
    }

    public static void seamlessResetScene(SceneChangeCallback callback) {
        if (scene() instanceof PixelScene) {
            ((PixelScene) scene()).saveWindows();
            switchNoFade((Class<? extends PixelScene>) sceneClass, callback);
        } else {
            resetScene();
        }
    }

    public static void seamlessResetScene() {
        seamlessResetScene(null);
    }

    @Override
    protected void switchScene() {
        super.switchScene();
        if (scene instanceof PixelScene) {
            ((PixelScene) scene).restoreWindows();
        }
    }

    @Override
    public void resize(int width, int height) {
        if (width == 0 || height == 0) {
            return;
        }

        if (scene instanceof PixelScene &&
                (height != Game.height || width != Game.width)) {
            PixelScene.noFade = true;
            ((PixelScene) scene).saveWindows();
        }

        super.resize(width, height);

        updateDisplaySize();

    }

    @Override
    public void destroy() {
        super.destroy();
        GameScene.endActorThread();
    }

    public void updateDisplaySize() {
        platform.updateDisplaySize();
    }

    public static void updateSystemUI() {
        platform.updateSystemUI();
    }
}
