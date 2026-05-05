package fr.uge.floor;

import java.util.List;

import fr.uge.item.Item;
import fr.uge.personnage.Hero;
/**
 * interface of the room
 * 
 */
public interface Room {

	public abstract List<Item> items();
	public abstract void addItem(Item item);
	public abstract void removeItem(Item item);
	public abstract void addHero(Hero hero);
	public abstract void removeHero();
	
	public default Item itemAt(float px, float py) {
		
	    if (this instanceof Wall) 
	        return null;

	    int decalage = 0;
	    for (Item item : items()) {
	      float x = 50;
	      float y = 50 + decalage;
	      float width = item.rotateWidth() + 50;
	      float height = item.rotateHeight();

	      if (px >= x && px <= x + width && py >= y && py <= y + height)
	        return item;
	      decalage += item.height() + 30;
	    }
	    return null;
		}
}
