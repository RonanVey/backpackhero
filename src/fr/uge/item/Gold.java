package fr.uge.item;

/**
 * class which implements gold
 */
public class Gold implements Item{
	private int amount;
	public Gold() {
		if (amount<0) 
			throw new IllegalArgumentException("amount can't be negative");
			this.amount=0;
		
	}
	/**
	 * return the shape
	 * @return the shape
	 */
	@Override
	public Shape shape() {
		// TODO Auto-generated method stub
		return Shape.rectangle(1, 1);
	}
	
	/**
	 * return gold
	 * @return String the name GOLD
	 */
	@Override
	public String name() {
		// TODO Auto-generated method stub
		return "GOLD";
	}
	
	/**
	 *  return the height
	 *  @return float height
	 */
	@Override
	public float height() {
		// TODO Auto-generated method stub
		return 100;
	}
	
	/**
	 *  return width
	 *  @return float width
	 */
	@Override
	public float width() {
		// TODO Auto-generated method stub
		return 100;
	}
	
	/**
	 *  return the energyPoint
	 *  @return int number of energypoint
	 */
	@Override
	public int energyPoint() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	/**
	 *  return the price
	 *  @return int price
	 */
	@Override
	public int price() {
		// TODO Auto-generated method stub
		return 0;
	}
	/**
	 *  return the manacoast
	 *  @return int 
	 */
	@Override
	public int manaCost() {
		// TODO Auto-generated method stub
		return 0;
	}

	/**
	 * return the amount
	 * @return int amount
	 */
	public int amount() {
		// TODO Auto-generated method stub
		return amount;
	}
	
	/**
	 * add the amount of gold to the bourse
	 * @param int amount
	 */
	public void addGold(int gold) {
		this.amount+=gold;
		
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
	@Override
	public Passif passif() {
		// TODO Auto-generated method stub
		return Passif.NONE;
	}


}
