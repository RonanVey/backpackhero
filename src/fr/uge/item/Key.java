package fr.uge.item;
/**
 * record for the key
 */
public record Key(String name,Shape shape) implements Item {
	/**
	 *return the name
	 *@return String key
	 */
	public String name() {
		return "KEY";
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
	 *  renvoie the energyPoint
	 *  @return int number of energypoint
	 */
	public int energyPoint() {
		return -1;
	}


	/**
	 *  return the price
	 *  @return int price
	 */
	public int price() {
		return 15;
	}

	/**
	 *  return the manacoast
	 *  @return int 
	 */
	public int manaCost() {
		return 0;
	}

	/**
	 *  return the rarity
	 *  @return rarity 
	 */
	@Override
	public Rarity rarity() {
		// TODO Auto-generated method stub
		return Rarity.RARE;
	}
	/**
	 *  return the passif
	 *  @return passif 
	 */
	public Passif passif() {
		return Passif.NONE;
	}
}
