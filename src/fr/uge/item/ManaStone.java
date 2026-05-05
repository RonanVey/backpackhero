package fr.uge.item;

import java.util.Objects;

/**
 * record which is implementing the manastone
 */
public record ManaStone(int manaCapacity,Shape shape) implements Consumable{
	public ManaStone{
	  Objects.requireNonNull(shape);
	  
	  if (manaCapacity<0)
	    throw new IllegalArgumentException("mana capacity is inferior to 0");
	}
	
	/**
	 *  return the height
	 *  @return float height
	 */
	public float height() {
		return 100;
	}

	/**
	 *  return width
	 *  @return float width
	 */
	public float width() {
		return 100;
	}
	
	/**
	 *  return the energyPoint
	 *  @return int number of energypoint
	 */
	public int energyPoint() {
		return 0;
	}

	/**
	 *  return the price
	 *  @return int price
	 */
	public int price() {
		return 0;
	}

	/**
	 * return the name
	 * @return String the name MANASTONE
	 */
	public String name() {
		return "MANASTONE";
	}

	/**
	 *  return the manacoast
	 *  @return int 
	 */
	public int manaCost() {
		return 0;
	}

	/**
	 * return the rarity
	 * @return rarity
	 */
	@Override
	public Rarity rarity() {
		// TODO Auto-generated method stub
		return Rarity.COMMON;
	}
	
	/**
	 * renvoie the passif
	 * @return  the passif
	 */
	public Passif passif() {
		return Passif.NONE;
	}
	
}
