package com.shatteredpixel.shatteredpixeldungeon.items.Skill;

import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfSunLight;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;

import java.util.ArrayList;

public class SkillBook extends Item {
    {
        image = ItemSpriteSheet.SKILL_BOOK;
        stackable = false;
        bones = false;
        unique = true;
        defaultAction = AC_ACT;
    }

    private static final String AC_ACT = "ACT";
    public int charge = 30;
    public int chargeCap = 150;

    @Override
    public ArrayList<String> actions(Hero hero) {
        ArrayList<String> actions = super.actions(hero);
        actions.add(AC_ACT);
        return actions;
    }

    @Override
    public void execute(Hero hero, String action) {
        super.execute(hero, action);
        if (action.equals(AC_ACT)) {

            if (sealed()) {
                GLog.w(Messages.get(SkillBook.class, "sealed"));
                return;
            }

            final int cost1 = scaledChargeCost(30,  5,  Dungeon.hero);
            final int cost2 = scaledChargeCost(60,  10, Dungeon.hero);
            final int cost3 = scaledChargeCost(100, 15, Dungeon.hero);

            GameScene.show(
                    new WndOptions(Messages.get(this, "name"),
                            Messages.get(this, "wnddesc") + infoWnd(),
                            Messages.get(this, "ac_skl1", cost1),
                            Messages.get(this, "ac_skl2", cost2),
                            Messages.get(this, "ac_skl3", cost3)) {

                        @Override
                        protected void onSelect(int index) {
                            Skill skill = null;
                            int chargeDown = 0;

                            if (index == 0) {
                                skill = hero.SK1;
                                chargeDown = cost1;
                            } else if (index == 1) {
                                skill = hero.SK2;
                                chargeDown = cost2;
                            } else if (index == 2) {
                                skill = hero.SK3;
                                chargeDown = cost3;
                            }

                            if (skill == null) {
                                GLog.w(Messages.get(SkillBook.class, "no_skill"));
                                return;
                            }

                            if (charge < chargeDown) {
                                GLog.w(Messages.get(SkillBook.class, "low_charge"));
                                return;
                            }

                            if (!skill.canUse()) return;

                            final int cost = chargeDown;
                            if (skill.targeted()) {
                                skill.setOnActivate(new Callback() {
                                    @Override
                                    public void call() {
                                        charge -= cost;
                                        updateQuickslot();
                                        Talent.onSkillUsed(Dungeon.hero);
                                    }
                                });
                                skill.doSkill();
                            } else {
                                charge -= cost;
                                updateQuickslot();

                                skill.doSkill();
                                Talent.onSkillUsed(Dungeon.hero);
                            }
                        }
                    });
        }
    }

    //SPECIAL_BOSS: a surviving Blood Magister seals skills for the (non-Black Snake) Talulah fight
    public static boolean sealed() {
        return Dungeon.isChallenged(Challenges.SPECIAL_BOSS) && Dungeon.mboss14 == 1
                && Dungeon.depth == 25 && Dungeon.bossLevel() && Dungeon.talucount < 4
                && Dungeon.level != null && Dungeon.level.locked;
    }

    private int scaledChargeCost(int baseCost, int minCost, Hero hero) {
        return Math.max(minCost, Math.round(baseCost / RingOfSunLight.SPBonus(hero)));
    }

    @Override
    public String info() {
        String info = desc();

        curUser = Dungeon.hero;

        info += "\n\n" + Messages.get(this, "spcharge", Math.round(charge));

        if (curUser.SK1 != null) {
            info += "\n\n" + curUser.SK1.name();
            info += " " + curUser.SK1.desc();
        }

        if (curUser.SK2 != null) {
            info += "\n\n" + curUser.SK2.name();
            info += " " + curUser.SK2.desc();
        }

        if (curUser.SK3 != null) {
            info += "\n\n" + curUser.SK3.name();
            info += " " + curUser.SK3.desc();
        }

        return info;
    }


    public String infoWnd() {
        String infoWnd = "";
        if (curUser.SK1 != null) {
            infoWnd += "\n\n" + curUser.SK1.name();
            infoWnd += " " + curUser.SK1.desc_wnd();
        }

        if (curUser.SK2 != null) {
            infoWnd += "\n\n" + curUser.SK2.name();
            infoWnd += " " + curUser.SK2.desc_wnd();
        }

        if (curUser.SK3 != null) {
            infoWnd += "\n\n" + curUser.SK3.name();
            infoWnd += " " + curUser.SK3.desc_wnd();
        }

        return infoWnd;
    }

    public void onHeroGainExp(float levelPercent, Hero hero) {
        super.onHeroGainExp(levelPercent, hero);

        float chargepur = 10 + (Dungeon.hero.lvl * 6) - 72;
        if (chargepur < 10) chargepur = 10;
        if (chargepur > 100) chargepur = 100;

        if (charge > 100) chargepur /= 2;

        charge += chargepur * levelPercent;
        if (charge > 150) charge = 150;
        updateQuickslot();
    }

    public void SetCharge(int cha) {
        charge += cha;
        if (charge > 150) charge = 150;
        updateQuickslot();
    }

    private static final String CHARGE = "charge";

    @Override
    public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);
        bundle.put(CHARGE, charge);
    }

    @Override
    public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);
        if (chargeCap > 0) charge = Math.min(chargeCap, bundle.getInt(CHARGE));
        else charge = bundle.getInt(CHARGE);
    }

    @Override
    public boolean isUpgradable() {
        return false;
    }

    @Override
    public boolean isIdentified() {
        return true;
    }

    @Override
    public String status() {

        //if the artifact isn't IDed, or is cursed, don't display anything
        if (!isIdentified() || cursed) {
            return null;
        }
        //display as percent
        if (chargeCap == 150)
            return Messages.format("%d%%", charge);


        //otherwise, if there's no charge, return null.
        return null;
    }
}
