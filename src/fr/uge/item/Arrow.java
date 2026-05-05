package fr.uge.item;

import java.util.Objects;

/**
 *  record of the arrow
 */
public record Arrow(String name,Rarity rarity) implements Item{
	public Arrow{
		Objects.requireNonNull(name);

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
		return rarity.rarityPrice()+1;
	}

	/**
	 *  return the manacoast
	 *  @return int 
	 */
	public int manaCost() {
		return 0;
	}

	/**
	 * we put the shape at 1 1
	 */
	@Override
	public Shape shape() {
		// TODO Auto-generated method stub
		return Shape.rectangle(1, 1);
	}
	
	
	/**
	 *  return the passif
	 *  @return Passif
	 */
	public Passif passif() {
		return Passif.NONE;
	}
}
