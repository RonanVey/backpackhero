package fr.uge.item;

/**
 * interface of the item
 */
public interface Item {

	public abstract Shape shape();
	public abstract String name();
	public abstract float height();
	public abstract float width();
	public abstract int energyPoint();
	public abstract int price();
	public abstract int manaCost();
	public abstract Passif passif();
	
	default float rotateWidth() {
		if (shape().numberRotation()==3 || shape().numberRotation()==1) 
			return height();
		else 
			return width();
	}
	
	
	default float rotateHeight() {
		if (shape().numberRotation()==3 || shape().numberRotation()==1) {
			return width();
		}else {
			return height();
		}
	}
	public abstract Rarity rarity();
	
	

}
