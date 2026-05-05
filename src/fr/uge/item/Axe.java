package fr.uge.item;

import java.util.Objects;

import fr.uge.personnage.StatusEffect;
/**
 *  record for the axe
 */
public record Axe(String name,Shape shape,int useCost,int damage,Rarity rarity, Passif passif,StatusEffect statusEffect) implements MeleeWeapon{
	public Axe {
    Objects.requireNonNull(shape);
    Objects.requireNonNull(name);
    Objects.requireNonNull(rarity);
    Objects.requireNonNull(passif);
    Objects.requireNonNull(statusEffect);
    if (useCost <= 0)
      throw new IllegalArgumentException("Pas de usecost <= 0");
    if (damage <= 0)
      throw new IllegalArgumentException("Pas de damage <= 0");
  }
  
	/**
	 *  return width
	 *  @return float width
	 */
  public float width() {
	    return 200;
	}
  
	/**
	 *  return the height
	 *  @return float height
	 */
  public float height() {
	    return 300;
	}
	
	/**
	 *  return the energyPoint
	 *  @return int number of energypoint
	 */
	public int energyPoint() {
		return useCost;
	}

	/**
	 *  return the price
	 *  @return int price
	 */
	public int price() {
		return (int) (rarity.rarityPrice()+damage*1.25);
	}
	
	/**
	 *  return the manacoast
	 *  @return int 
	 */
	public int manaCost() {
		return 0;
	}

}

