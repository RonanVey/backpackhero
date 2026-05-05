package fr.uge.item;

import java.util.Objects;

public record Wand(String name,Shape shape,int manaCost,int damage,Rarity rarity,Passif passif) implements MagicObject{
  public Wand {
    Objects.requireNonNull(shape);
		Objects.requireNonNull(name);
		Objects.requireNonNull(rarity);
		Objects.requireNonNull(passif);
		if (manaCost <= 0)
		  throw new IllegalArgumentException("Pas de usecost <= 0");
		if (damage <= 0)
		  throw new IllegalArgumentException("Pas de damage <= 0");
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
		return (int) (rarity.rarityPrice()+damage);
	}

}
