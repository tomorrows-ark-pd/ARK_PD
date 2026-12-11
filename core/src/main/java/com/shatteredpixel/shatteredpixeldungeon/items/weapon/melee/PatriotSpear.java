package com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee;


import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hex;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.ImpShopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Shopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ShadowParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfElements;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfMight;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfTenacity;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class PatriotSpear extends MeleeWeapon {
    {
        image = ItemSpriteSheet.REQUIEM;
        hitSound = Assets.Sounds.HIT_SPEAR;
        hitSoundPitch = 1.01f;

        tier = 5;
        DLY = 2f; // 공격속도 50%
    }

    @Override
    public int max(int lvl) {
        if (Dungeon.hero.belongings.armor instanceof PlateArmor) {
            if (Dungeon.hero.belongings.getItem(RingOfMight.class) != null && Dungeon.hero.belongings.getItem(RingOfTenacity.class) != null) {
                if (Dungeon.hero.belongings.getItem(RingOfTenacity.class).isEquipped(Dungeon.hero) && Dungeon.hero.belongings.getItem(RingOfMight.class).isEquipped(Dungeon.hero))
                    return 2 * (tier + 2) +    //14
                            lvl * (tier - 2);   // +3
            }
        }
        return  2*(tier) +    //10
                lvl*(tier-3);   // +2
    }


    @Override
    public int proc(Char attacker, Char defender, int damage) {

        for (int count = 0; count<3; count++) {
            if (defender.isAlive()) {
                defender.damage(attacker.damageRoll() - defender.drRoll(), attacker);
                defender.sprite.burst(CharSprite.NEGATIVE, 10);
            }
        }

        return super.proc(attacker, defender, damage);
    }

    @Override
    protected boolean hasPassive() {
        return true;
    }

    //set bonus: curses and damages adjacent enemies every turn
    @Override
    protected void passiveTurn(Hero hero) {
        if (!(hero.belongings.armor() instanceof PlateArmor)) return;
        Ring might = hero.belongings.getItem(RingOfMight.class);
        Ring tenacity = hero.belongings.getItem(RingOfTenacity.class);
        if (might == null || tenacity == null || !might.isEquipped(hero) || !tenacity.isEquipped(hero)) return;

        for (Mob mob : Dungeon.level.mobs.toArray(new Mob[0])) {
            if (Dungeon.level.adjacent(mob.pos, hero.pos) && mob.alignment != Char.Alignment.ALLY && !mob.properties().contains(Char.Property.NPC)
                    && !(mob instanceof Shopkeeper) && !(mob instanceof ImpShopkeeper)) {
                mob.sprite.emitter().burst(ShadowParticle.CURSE, 15);
                Buff.affect(mob, Hex.class, 3f);
                int dmg = mob.HP / 8;
                dmg = Math.min(dmg, 30);
                dmg = Math.max(3, dmg);
                mob.damage(dmg, hero);
            }
        }
        hero.sprite.emitter().burst(ShadowParticle.UP, 2);
    }

    @Override
    public int defenseFactor( Char owner ) {
        return 3+2*buffedLvl();     //4 extra defence, plus 2 per level;
    }

    public String statsInfo(){
        if (isIdentified()){
            return Messages.get(this, "stats_desc", 3+2*buffedLvl());
        } else {
            return Messages.get(this, "typical_stats_desc", 3);
        }
    }

    @Override
    public String desc() {
        String info = Messages.get(this, "desc");
        if (Dungeon.hero.belongings.armor instanceof PlateArmor) {
            if (Dungeon.hero.belongings.getItem(RingOfMight.class) != null && Dungeon.hero.belongings.getItem(RingOfTenacity.class) != null) {
                if (Dungeon.hero.belongings.getItem(RingOfTenacity.class).isEquipped(Dungeon.hero) && Dungeon.hero.belongings.getItem(RingOfMight.class).isEquipped(Dungeon.hero))
                    info += "\n\n" + Messages.get(PatriotSpear.class, "setbouns");
            }
        }

        return info;
    }
}
