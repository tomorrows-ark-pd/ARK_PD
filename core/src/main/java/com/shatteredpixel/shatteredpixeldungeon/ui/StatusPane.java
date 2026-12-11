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

package com.shatteredpixel.shatteredpixeldungeon.ui;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDAction;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.HeroSprite;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndGame;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndHero;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndJournal;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndTitledMessage;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.watabou.input.GameAction;
import com.watabou.noosa.BitmapText;
import com.watabou.noosa.Camera;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.NinePatch;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.particles.Emitter;
import com.watabou.noosa.ui.Button;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.ColorMath;

public class StatusPane extends Component {

    private NinePatch bg;
    private Image avatar;
    public static float talentBlink;
    private float warning;

    private int lastTier = 0;

    private Image rawShielding;
    private Image shieldedHP;
    private Image hp;
    private BitmapText hpText;

    private Image exp;

    private BossHealthBar bossHP;
    private BossMultiHealthBar bossMultiHP;

    private int lastLvl = -1;

    private BitmapText level;
    private BitmapText depth;

    private DangerIndicator danger;
    private StairIndicator stairUp;
    private StairIndicator stairDown;
    private BuffIndicator buffs;
    private Compass compass;

    private JournalButton btnJournal;
    private Button depthButton;
    private MenuButton btnMenu;

    private Toolbar.PickedUpItem pickedUp;

    private BitmapText version;

    private Button heroInfo;

    public static final int HP_WIDTH = 64;
    //width of the depth/journal/menu cluster on the right of the pane
    public static final int MENU_WIDTH = 45;

    //potentially extends the hero portrait space to avoid some cutouts
    public static float heroPaneExtraWidth = 0;
    private NinePatch heroPaneCutout;
    //potentially shrinks the hp bar to avoid some cutouts
    public static int hpBarMaxWidth = HP_WIDTH;
    //potentially adjusts the row(s) of the the buff indicator to avoid some cutouts
    public static float[] buffBarRowMaxWidths;
    public static float[] buffBarRowAdjusts;

    @Override
    protected void createChildren() {

        bg = new NinePatch(Assets.Interfaces.STATUS, 0, 0, 128, 36, 85, 0, 45, 0);
        add(bg);

        heroPaneCutout = new NinePatch(Assets.Interfaces.STATUS, 0, 0, 5, 36, 4, 0, 0, 0);
        heroPaneCutout.visible = false;
        add(heroPaneCutout);

        heroInfo = new Button() {
            @Override
            protected void onClick() {
                Camera.main.panTo(Dungeon.hero.sprite.center(), 5f);
                GameScene.show(new WndHero());
            }

            @Override
            public GameAction keyAction() {
                return SPDAction.HERO_INFO;
            }
        };
        add(heroInfo);

        btnJournal = new JournalButton();
        add(btnJournal);

        //sits over the depth part of the journal button; shows the floor feeling, else opens the journal
        depthButton = new Button() {
            @Override
            protected void onClick() {
                super.onClick();
                if (Dungeon.level.feeling == Level.Feeling.NONE) {
                    GameScene.show(new WndJournal());
                } else {
                    GameScene.show(new WndTitledMessage(Icons.getLarge(Dungeon.level.feeling),
                            Messages.titleCase(Dungeon.level.feeling.title()),
                            Dungeon.level.feeling.desc()));
                }
            }
        };
        add(depthButton);

        btnMenu = new MenuButton();
        add(btnMenu);

        avatar = HeroSprite.avatar(Dungeon.hero.heroClass, lastTier);
        add(avatar);

        talentBlink = 0;

        if (Dungeon.depth > 30) compass = new Compass(Dungeon.level.exit());
        else
            compass = new Compass(Statistics.amuletObtained ? Dungeon.level.entrance() : Dungeon.level.exit());
        add(compass);

        rawShielding = new Image(Assets.Interfaces.SHLD_BAR);
        rawShielding.alpha(0.5f);
        add(rawShielding);

        shieldedHP = new Image(Assets.Interfaces.SHLD_BAR);
        add(shieldedHP);

        hp = new Image(Assets.Interfaces.HP_BAR);
        add(hp);

        hpText = new BitmapText(PixelScene.pixelFont);
        hpText.alpha(0.6f);
        add(hpText);

        exp = new Image(Assets.Interfaces.XP_BAR);
        add(exp);

        bossHP = new BossHealthBar();
        add(bossHP);

        bossMultiHP = new BossMultiHealthBar();
        add(bossMultiHP);

        level = new BitmapText(PixelScene.pixelFont);
        level.hardlight(0xFFFFAA);
        add(level);

        depth = new BitmapText(Integer.toString(Dungeon.depth), PixelScene.pixelFont);
        depth.hardlight(0xCACFC2);
        depth.measure();
        add(depth);

        danger = new DangerIndicator();
        add(danger);

        stairUp = new StairIndicator(true);
        add(stairUp);

        stairDown = new StairIndicator(false);
        add(stairDown);

        buffs = new BuffIndicator(Dungeon.hero);
        add(buffs);

        add(pickedUp = new Toolbar.PickedUpItem());

        version = new BitmapText("v" + Game.version, PixelScene.pixelFont);
        version.alpha(0.5f);
        add(version);
    }

    @Override
    protected void layout() {

        height = 32;

        float heroPaneWidth = 30 + heroPaneExtraWidth;

        bg.x = x + heroPaneExtraWidth;
        bg.y = y;
        bg.size(width - heroPaneExtraWidth, bg.height);

        if (heroPaneExtraWidth > 0) {
            heroPaneCutout.visible = true;
            heroPaneCutout.x = x;
            heroPaneCutout.y = y;
            heroPaneCutout.size(heroPaneExtraWidth + 4, heroPaneCutout.height);
        }

        heroInfo.setRect(x, y + 1, heroPaneWidth, 30);

        exp.x = x;
        exp.y = y;

        avatar.x = bg.x + 15 - avatar.width / 2f;
        avatar.y = bg.y + 16 - avatar.height / 2f;
        PixelScene.align(avatar);

        compass.x = avatar.x + avatar.width / 2f - compass.origin.x;
        compass.y = avatar.y + avatar.height / 2f - compass.origin.y;
        PixelScene.align(compass);

        hp.x = shieldedHP.x = rawShielding.x = x + heroPaneWidth;
        hp.y = shieldedHP.y = rawShielding.y = y + 3;

        hpText.scale.set(PixelScene.align(0.5f));
        hpText.x = hp.x + 1;
        hpText.y = hp.y + (hp.height - (hpText.baseLine() + hpText.scale.y)) / 2f;
        hpText.y -= 0.001f; //prefer to be slightly higher
        PixelScene.align(hpText);

        layoutLevel();

        if (buffBarRowMaxWidths != null) {
            buffs.rowWidthLimits = buffBarRowMaxWidths;
        }
        if (buffBarRowAdjusts != null) {
            buffs.rowHeightAdjusts = buffBarRowAdjusts;
        }
        buffs.setPos(x + heroPaneWidth + 1, y + 9);

        //lowered by each extra buff row a cutout can cause
        float bossTop = y + 20;
        for (int row = 1; row < buffs.rowWidthLimits.length - 1 && buffs.rowWidthLimits[row] != 0; row++) {
            bossTop += BuffIndicator.SIZE + 1 + buffs.rowHeightAdjusts[row + 1];
        }

        bossHP.setPos(x + 6 + (width - bossHP.width()) / 2, bossTop);

        bossMultiHP.setPos(x + 6 + (width - bossHP.width()) / 2, bossTop);

        depth.x = x + width - 35.5f - depth.width() / 2f;
        depth.y = y + 8f - depth.baseLine() / 2f;
        PixelScene.align(depth);

        danger.setPos(x + width - danger.width(), y + 20);

        stairUp.setPos(x + width - stairUp.width(), danger.bottom() + 1);
        stairDown.setPos(x + width - stairDown.width(), stairUp.bottom() + 1);

        btnJournal.setPos(x + width - 42, y + 1);
        depthButton.setRect(btnJournal.left(), btnJournal.top(), 13, btnJournal.height());

        btnMenu.setPos(x + width - btnMenu.width(), y + 1);

        version.scale.set(PixelScene.align(0.5f));
        version.measure();
        version.x = x + width - version.width();
        version.y = btnMenu.bottom() + (4 - version.baseLine());
        PixelScene.align(version);
    }

    private static final int[] warningColors = new int[]{0x660000, 0xCC0000, 0x660000};

    @Override
    public void update() {
        super.update();

        int health = Dungeon.hero.HP;
        int shield = Dungeon.hero.shielding();
        int max = Dungeon.hero.HT;

        if (!Dungeon.hero.isAlive()) {
            avatar.tint(0x000000, 0.5f);
        } else if ((health / (float) max) < 0.3f) {
            warning += Game.elapsed * 5f * (0.4f - (health / (float) max));
            warning %= 1f;
            avatar.tint(ColorMath.interpolate(warning, warningColors), 0.5f);
        } else if (talentBlink > 0) {
            talentBlink -= Game.elapsed;
            avatar.tint(1, 1, 0, (float) Math.abs(Math.sin(2 * talentBlink) / 2f));
        } else {
            avatar.resetColor();
        }

        float hpScale = Math.min(hpBarMaxWidth, HP_WIDTH) / (float) HP_WIDTH;
        hp.scale.x = hpScale * Math.max(0, (health - shield) / (float) max);
        shieldedHP.scale.x = hpScale * health / (float) max;
        rawShielding.scale.x = hpScale * Math.min(1f, shield / (float) max);

        if (shield <= 0) {
            hpText.text(health + "/" + max);
        } else {
            hpText.text(health + "+" + shield + "/" + max);
        }

        exp.scale.x = (width / exp.width) * Dungeon.hero.exp / Dungeon.hero.maxExp();

        if (Dungeon.hero.lvl != lastLvl) {

            if (lastLvl != -1) {
                Emitter emitter = (Emitter) recycle(Emitter.class);
                emitter.revive();
                emitter.pos(x + heroPaneExtraWidth + 27, y + 27);
                emitter.burst(Speck.factory(Speck.STAR), 12);
            }

            lastLvl = Dungeon.hero.lvl;
            level.text(Integer.toString(lastLvl));
            layoutLevel();
        }

        int tier = Dungeon.hero.tier();
        if (tier != lastTier) {
            lastTier = tier;
            avatar.copy(HeroSprite.avatar(Dungeon.hero.heroClass, tier));
        }
    }

    private void layoutLevel() {
        level.measure();
        level.x = x + heroPaneExtraWidth + 27.5f - level.width() / 2f;
        level.y = y + 28.0f - level.baseLine() / 2f;
        PixelScene.align(level);
    }

    public void Avaterupdate() {
        avatar.copy(HeroSprite.avatar(Dungeon.hero.heroClass, lastTier));

    }

    public void pickup(Item item, int cell) {
        pickedUp.reset(item,
                cell,
                btnJournal.journalIcon.x + btnJournal.journalIcon.width() / 2f,
                btnJournal.journalIcon.y + btnJournal.journalIcon.height() / 2f);
    }

    public void flash() {
        btnJournal.flashing = true;
    }

    public void updateKeys() {
        btnJournal.updateKeyDisplay();
    }

    private static class JournalButton extends Button {

        private Image bg;
        private Image journalIcon;
        private KeyDisplay keyIcon;

        private boolean flashing;

        public JournalButton() {
            super();

            width = bg.width + 13; //includes the depth display to the left
            height = bg.height + 4;
        }

        @Override
        public GameAction keyAction() {
            return SPDAction.JOURNAL;
        }

        @Override
        protected void createChildren() {
            super.createChildren();

            bg = new Image(Assets.Interfaces.MENU, 2, 2, 13, 11);
            add(bg);

            journalIcon = new Image(Assets.Interfaces.MENU, 31, 0, 11, 7);
            add(journalIcon);

            keyIcon = new KeyDisplay();
            add(keyIcon);
            updateKeyDisplay();
        }

        @Override
        protected void layout() {
            super.layout();

            bg.x = x + 13;
            bg.y = y + 2;

            journalIcon.x = bg.x + (bg.width() - journalIcon.width()) / 2f;
            journalIcon.y = bg.y + (bg.height() - journalIcon.height()) / 2f;
            PixelScene.align(journalIcon);

            keyIcon.x = bg.x + 1;
            keyIcon.y = bg.y + 1;
            keyIcon.width = bg.width - 2;
            keyIcon.height = bg.height - 2;
            PixelScene.align(keyIcon);
        }

        private float time;

        @Override
        public void update() {
            super.update();

            if (flashing) {
                journalIcon.am = (float) Math.abs(Math.cos(3 * (time += Game.elapsed)));
                keyIcon.am = journalIcon.am;
                if (time >= 0.333f * Math.PI) {
                    time = 0;
                }
            }
        }

        public void updateKeyDisplay() {
            keyIcon.updateKeys();
            keyIcon.visible = keyIcon.keyCount() > 0;
            journalIcon.visible = !keyIcon.visible;
            if (keyIcon.keyCount() > 0) {
                bg.brightness(.8f - (Math.min(6, keyIcon.keyCount()) / 20f));
            } else {
                bg.resetColor();
            }
        }

        @Override
        protected void onPointerDown() {
            bg.brightness(1.5f);
            Sample.INSTANCE.play(Assets.Sounds.CLICK);
        }

        @Override
        protected void onPointerUp() {
            if (keyIcon.keyCount() > 0) {
                bg.brightness(.8f - (Math.min(6, keyIcon.keyCount()) / 20f));
            } else {
                bg.resetColor();
            }
        }

        @Override
        protected void onClick() {
            flashing = false;
            time = 0;
            keyIcon.am = journalIcon.am = 1;
            GameScene.show(new WndJournal());
        }

    }

    private static class MenuButton extends Button {

        private Image image;

        public MenuButton() {
            super();

            width = image.width + 4;
            height = image.height + 4;
        }

        @Override
        protected void createChildren() {
            super.createChildren();

            image = new Image(Assets.Interfaces.MENU, 17, 2, 12, 11);
            add(image);
        }

        @Override
        protected void layout() {
            super.layout();

            image.x = x + 2;
            image.y = y + 2;
        }

        @Override
        protected void onPointerDown() {
            image.brightness(1.5f);
            Sample.INSTANCE.play(Assets.Sounds.CLICK);
        }

        @Override
        protected void onPointerUp() {
            image.resetColor();
        }

        @Override
        protected void onClick() {
            GameScene.show(new WndGame());
        }
    }
}
