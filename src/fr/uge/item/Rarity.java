package fr.uge.item;

/**
 * enum for the rarity
 */
public enum Rarity {
	COMMON,
	RARE,
	LEGENDARY;
	
	/**
	 * give the price based of the rarity
	 * @return int 
	 */
	public int rarityPrice() {
		return switch(this) {
		case COMMON -> 5;
		case RARE -> 10;
		case LEGENDARY -> 20;
		};
	}
	/**
	 * give the damage based of the rarity
	 * @return int
	 */
	public double rarityDamage() {
		return switch(this) {
		case COMMON -> 1.2;
		case RARE -> 1.4;
		case LEGENDARY -> 2;
		};
	}
	/**
	 * give the protection based of the rarity
	 * @return int
	 */
	public int rarityProtection() {
		return switch(this) {
		case COMMON -> 1;
		case RARE -> 2;
		case LEGENDARY -> 4;
		};
	}
	/**
	 * give the rarity based of the floor
	 * @return Rarirty
	 */
	public static Rarity random(int floor) {
    int roll = (int)(Math.random() * 100);
    switch(floor) {
    case 1:
    	if (roll<50) return COMMON;
    	if (roll <90) return RARE;
    	return LEGENDARY;
    case 2:
    	if (roll<30) return COMMON;
    	if (roll <80) return RARE;
    	return LEGENDARY;
    case 3:
    	if (roll<10) return COMMON;
    	if (roll <70) return RARE;
    	return LEGENDARY;
    	
    default:
    	return COMMON;
    }

	}
	

}
