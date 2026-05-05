package fr.uge.item;

import java.util.Objects;

/**
 *  record which implements the shield
 */
public record Shield(String name,Shape shape,int protection,int useCost,Rarity rarity,Passif passif) implements Armor{
  public Shield {
    Objects.requireNonNull(shape);
		Objects.requireNonNull(name);
		Objects.requireNonNull(rarity);
		Objects.requireNonNull(passif);
		if (protection < 0)
		  throw new IllegalArgumentException("Pas de damage < 0");
		if (useCost < 0)
			throw new IllegalArgumentException("usecost inferieur a 0");
	}

	/**
	 *  return the height
	 *  @return float height
	 */
	public float height() {
		return 200;
	}
	
	/**
	 *  return width
	 *  @return float width
	 */
	public float width() {
		return 200;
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
		return (int) (rarity.rarityPrice()+protection*1.25);
	}
	
	/**
	 *  return the manacoast
	 *  @return int 
	 */
	public int manaCost() {
		return 0;
	}

}
