
package fr.uge.floor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import fr.uge.item.Item;
import fr.uge.personnage.Hero;
/**
 * this class implement the emptyroom
 */
public class EmptyRoom implements Room {
	private List<Item> items;
	private Hero hero;
	
	
	public EmptyRoom(List<Item> items, Hero hero) {
		Objects.requireNonNull(items,"items is null");
		//hero can be null here
		this.items = new ArrayList<>(items);
		this.hero = hero;
	}
	
	/**
	 * add an item on the list of items in the room
	 * @param item
	 */
	public void addItem(Item item) {
		Objects.requireNonNull(item, "item is NULL");
		items.add(item);
	}
	
	/**
	 * remove an item from the list of item in the room
	 * @param Item
	 */
	public void removeItem(Item item) {
		Objects.requireNonNull(item, "item is NULL");
		items.remove(item);
	}

	/**
	 * get the list of items in the room
	 * @return list
	 */
	public List<Item> items() {
		return List.copyOf(items);
	}
	
	/**
	 * remove hero from the room
	 */
	public void removeHero() {		
		this.hero = null;
	}
	
	/**
	 * add hero from the room
	 * @param a Hero
	 */
	public void addHero(Hero hero) {
		Objects.requireNonNull(hero);
		this.hero = hero;
	}
	
}
