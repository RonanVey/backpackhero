package fr.uge.item;

import java.util.Objects;
import java.util.Set;

/**
 * record for the bow
 */
public record Bow(String name,Shape shape,int useCost,int damage,Rarity rarity,Passif passif) implements RangeWeapon{
	public Bow {
	  Objects.requireNonNull(shape);
	  Objects.requireNonNull(name);
	  Objects.requireNonNull(rarity);
	  Objects.requireNonNull(passif);
	  if (useCost <= 0)
	    throw new IllegalArgumentException("Pas de usecost <= 0");
	  if (damage <= 0)
	    throw new IllegalArgumentException("Pas de damage <= 0");
	}
	
	/**
	 * return the shape
	 * @return the shape
	 */
  public Set<Point> points() {
    return shape.points();
  }
 
	/**
	 *  return the height
	 *  @return float height
	 */
	public float height() {
		return 300;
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



