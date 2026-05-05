package fr.uge.game;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import fr.uge.floor.EnemyRoom;
import fr.uge.item.Armor;
import fr.uge.item.Item;
import fr.uge.item.MagicObject;
import fr.uge.item.ManaStone;
import fr.uge.item.MeleeWeapon;
import fr.uge.item.RangeWeapon;
import fr.uge.personnage.Enemy;
import fr.uge.personnage.Hero;
import fr.uge.personnage.StatusEffect;

/**
 * class which do the fighting in the game
 */
public class Fight {
	private final Hero hero;
	private final EnemyRoom enemyRoom;
	private boolean isActive;
	private int score;
	
	public Fight(Hero hero, EnemyRoom enemyRoom) {
		Objects.requireNonNull(hero);
		Objects.requireNonNull(enemyRoom);
		this.hero = hero;
		this.enemyRoom = enemyRoom;
		this.isActive = true;
		this.score = 0;

	}
	
	
	/**
	 * getter for the hero
	 * @return Hero hero
	 */
	public Hero hero() {
		return hero;
	}
	/**
	 * getter for the list of enemies
	 * @return List<Enemy> enemies
	 */
	public List<Enemy> enemies(){
		return enemyRoom.enemies();
	}
	
	
	/**
	 * action of using armor
	 * @param Armor armor
	 * @param int protection
	 * @return boolean
	 */
	public boolean useArmor(Armor armor,int protection) {
		Objects.requireNonNull(armor);
		int energyCost = armor.energyPoint();
		if (hero.useEnergy(energyCost)) {
			hero.addArmorPoint(protection);
			return true;
		}
		return false;
	}
	
	/**
	 * action of using manastone
	 * @param ManaStone manastone
	 */
	public void useManaStone(ManaStone manastone) {
		Objects.requireNonNull(manastone);
		hero.addMana(manastone.manaCapacity());
		hero.backpack().remove(manastone);
	}
	
	
	private int giveRewards(Enemy enn) {
		Objects.requireNonNull(enn);
		int xpGained = enn.xpGiven();
		int lvlUp = hero.gainXP(xpGained);
		int randomGold =  (3 + (int)(Math.random() * 6 ));
		int value = randomGold + (int)(enn.HP()/10) + (int)(enn.damage()/5);
		hero.backpack().updateGold(value);
		hero.goldFromBackpack();
		return lvlUp;
	}
	private int handleEnemyDeath(Enemy enn) {
		Objects.requireNonNull(enn);
		int lvlUp = giveRewards(enn);
		enemyRoom.removeEnemy(enn);
		score += enn.HPMax();
		return lvlUp;
	}
	
	/**
	 * action of using manaobject
	 * @param MagicObject
	 * @param enn
	 * @param int damage
	 * @return int
	 */
	public int useMagicObject(MagicObject magic, Enemy enn,int damage) {
		Objects.requireNonNull(magic);
		Objects.requireNonNull(enn);
		if (hero.mana() < magic.manaCost())
			return -1;
		hero.useMana(magic.manaCost());
		enn.takeDmg(damage);
		if (enn.isDead()) {
			return handleEnemyDeath(enn);
		}
		return 0;
	}
	
	
	/**
	 * attacking the enemy
	 * @param Item item
	 * @param Enemy enn
	 * @param int damage
	 * @return int
	 */
	public int attackEnemy(Item item, Enemy enn,int damage) {
		Objects.requireNonNull(item);
		Objects.requireNonNull(enn);
		if (item instanceof RangeWeapon ) {
			if (!hero.backpack().hasArrow()) {
				return -1;
			}
		}
		int energyCost = item.energyPoint();
		if (!hero.useEnergy(energyCost))
			return -1;
		if (item instanceof RangeWeapon) {
			hero.backpack().useArrow();
		}
		enn.takeDmg(damage);
		if (enn.isDead())
			return handleEnemyDeath(enn);
		if (item instanceof MeleeWeapon meleeWeapon  && meleeWeapon.statusEffect() != StatusEffect.NONE)
			enn.applyStatus(meleeWeapon.statusEffect(),2);
		return 0;
	}
	
	/**
	 * handling the end of the hero turn
	 * 
	 */
	public void endTurn() {
		Iterator<Enemy> iterator = enemyRoom.enemies().iterator();
		while (iterator.hasNext()) {
			Enemy enn = iterator.next();
			enn.handleStatusEffect();
			if (enn.isDead()) {
				giveRewards(enn);
				iterator.remove();
				continue;
			}
			if (enn.statusEffect() != StatusEffect.FREEZE) {
				enn.action(hero);
				enn.announceAction();
			}
		}
		hero.resetEnergy();
		hero.resetProtection();
		hero.addManaObjects();
	}
	
	/**
	 * getter for the score
	 * @return score
	 */
	public int score() {
		return score;
	}
}
