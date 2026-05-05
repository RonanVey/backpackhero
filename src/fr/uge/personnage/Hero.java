package fr.uge.personnage;

import java.util.Objects;

import fr.uge.backpack.Backpack;
import fr.uge.item.Armor;
import fr.uge.item.Gold;
import fr.uge.item.Item;
import fr.uge.item.Key;
import fr.uge.item.MagicObject;
import fr.uge.item.ManaStone;
import fr.uge.item.MeleeWeapon;
import fr.uge.item.RangeWeapon;

/**
 *  class implementing the hero
 */
public class Hero {
  private final String name;
  private int HPmax;
  private int HP;
  private final Backpack backpack;
  private boolean isDead;
  private int protection;

  private int mana;
  private int XPmax;
  private int XP;
  private int energyPoint;
  private int energyPointMax;
  private int gold;
  public Hero (String name,int HPmax, int HP,Backpack backpack,int protection) {

    Objects.requireNonNull(name);
    Objects.requireNonNull(backpack);
    if (HPmax <= 0)
      throw new IllegalArgumentException("HPmax sont inferieurs a 1");
    if (HP <= 0)
      throw new IllegalArgumentException("HP sont inferieurs a 1");

    this.name = name;
    this.HPmax = HPmax;
    this.HP = HP;
    this.backpack = backpack;
    this.isDead=false;
    this.protection = protection;

    this.mana = 0;
    this.XPmax = 100;
    this.XP = 0;
    this.energyPoint = 3;
    this.energyPointMax = 3;
    this.gold = 0;
  }
  
  /**
   *  remove hp of the hero
   *  @param int 
   */
  public void takeDmg(int degat_recu) {
    if (degat_recu <= 0)
       throw new IllegalArgumentException("Degats recus sont inferieurs a 1");
    int dmg = Math.max(0,degat_recu - protection);
    HP = HP - dmg;
    if (HP <= 0) 
      this.isDead=true;
  }
  
  /**
   *  get the HP of the hero
   *  @return int hp
   */
  public int HP() {
	  return HP;
  }
  
  /**
   *  get the Hpmax of the hero
   *  @return int hpmax
   */
  public int HPmax() {
      return HPmax;
  }
  
  /**
   *  get the protection of the hero
   *  @return int protection
   */
  public int protection() {
	  return protection;
  }
  
  
  /**
   *  adds armor to the hero
   *  @param amount of armor point
   */
  public void addArmorPoint(int point_armure) {
  if (point_armure <= 0)
    throw new IllegalArgumentException("Point d'armure inferieurs a 1");
  protection += point_armure;
  }
  
  /**
   *  do the action of the hero
   *  @param item
   *  @param Enemy enn
   *  @return int 
   */
  public int heroAction (Item item, Enemy enn) {// enn can be null (when we use the shield)
	  Objects.requireNonNull(item);
    if (item instanceof Armor armor) {
      addArmorPoint(armor.protection());
      return 1;
    }
    if (item instanceof MeleeWeapon w ) {
    	enn.takeDmg(w.damage());
    	return 1;
    }
    if (item instanceof RangeWeapon w ) {
    	enn.takeDmg(w.damage());
    	return 1;
    }
    if (item instanceof MagicObject m ) {
    	enn.takeDmg(m.damage());
    	return 1;
    }
    return 0;
  }
  
  /**
   *  get the name of the hero
   *  @return String name
   */
  public String name() {
    return name;
  }
  
  /**
   *  get the height of the hero
   *  @return int height
   */
  public int height() {
  	return 100;
  }
  
  /**
   *  get the width of the hero
   *  @return int width
   */
  public int weight() {
  	return 30;
  }
  
  /**
   *  get the XP of the hero
   *  @return int xp
   */
  public int XP() {
  	return XP;
  }
  
  /**
   *  get the XP of the hero
   *  @return int xpmax
   */
  public int XPMax() {
  	return XPmax;
  }
  
  /**
   *  heals the hero (adding hp)
   *  @param int gainHeal
   */
  public void heal(int gainHeal) {
	  if (HP + gainHeal > HPmax) 
		  HP=HPmax;
	  else 
		  HP+=gainHeal;
  }

  /**
   *  tells us if the hero has a key in the backpack
   *  @return boolean true if yes otherwise false
   */
  public boolean hasKey() {
	for (Item[] items : backpack.getItems()) {
		for (Item item: items) {
			if (item instanceof Key) 
				return true;
		}
	}
	return false;
  }
  
  
  
  /**
   *  get the energyPoint of the hero
   *  @return int energyPoint
   */
  public int energyPoint() {
  	return energyPoint;
  }
  
  /**
   *  get the energyMax of the hero
   *  @return int energyMAx
   */
  public int energyMax() {
  	return energyPointMax;
  }
  
  /**
   *  reset the energy of the hero
   * 
   */
  public void resetEnergy() {
  	this.energyPoint = energyPointMax;
  }
  
  /**
   *  use energy of the hero (remove energy) if we cant we return false
   *  @return boolean true if we can use the energy otherwise false
   */
  public boolean useEnergy(int cost) {
  	if (energyPoint >= cost) {
  		energyPoint -= cost;
  		return true;
  	}
  	return false;
  }

  
  /**
   *  increase the XP of the hero if we are over xpmax we reset and return 1
   *  @param int xp
   *  @return int (lvl up)
   * 
   */
  public int gainXP(int xp) {
  	if (this.XP +xp >= this.XPmax) {
  		this.XP = (XP+ xp)%this.XPmax;
  		return 1;
  	}
  	else {
  		this.XP += xp;
  		return 0;
  	}

  }
  
  /**
   *  reset the protection of the hero
   * 
   */
  public void resetProtection() {
	  this.protection= 0;
  }

  /**
   *  get the mana of the hero
   *  @return int mana
   * 
   */
  public int mana() {
	  return mana;
  }
  
  /**
   *  remove the mana of the hero
   * 
   */
  public void removeMana() {
	  this.mana = 0;
  }
  
  /**
   *  decrease the mana based of the amount
   *  @param int amount
   *  
   * 
   */
  public void useMana(int amount) {
	  if (mana-amount<0) 
		  mana = 0;
	  else 
		  mana-= amount;
  }
  

  /**
   *  add mana to the hero
   * @param int amount of mana
   */
  public void addMana(int amount) {
	  if (amount<0) {
		  throw new IllegalArgumentException("mana cant be negative");
	  }
	  mana+=amount;

  }
  
  /**
   *  verify if we can add mana to the hero
   * 
   */
  public void addManaObjects() {
	  for (var item: backpack.itemOrigins().keySet()) {
		  if (item instanceof ManaStone manaStone) {
			  	addMana(manaStone.manaCapacity());
		  }
		  
	  }
  }
  
  
  /**
   *  update the gold of the hero based on the gold in the bourse in the backpack
   * 
   */
  public int getGold() {
  	int countGold = 0;
  	for (var item:backpack.itemOrigins().keySet()) {
  		if (item instanceof Gold gold) {
  			countGold+=gold.amount();
  			
  		}
  	}
  	return countGold;
  }
  
  /**
   * get the gold from the backpack
   * 
   */
  public void goldFromBackpack() {
  	this.gold = getGold();
  }
  
  
  /**
   *  give us the amount of gold we have
   *  @return int gold
   * 
   */
  public int gold() {
  	return gold;
  }
  
  
  /**
   *  getting the backapck
   *  @return backpack
   * 
   */
  public Backpack backpack() {
  	return backpack;
  }
  
  /**
   *  if we remove a malediction we get -1 energymax
   * 
   */
  public void maledictionEnergyMax() {
  	energyPointMax = 2;
  	energyPoint =2 ;
  }
  
  /**
   *  we get back 3 energypointMax
   * 
   */
  public void resetEnergyMaxMalediction() {
  	energyPointMax = 3;
  	energyPoint = 3;
  }

}
