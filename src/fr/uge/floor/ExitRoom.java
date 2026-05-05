package fr.uge.floor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import fr.uge.item.Item;
import fr.uge.personnage.Hero;
/**
 * implementing the  exitroom
 *
 */
public class ExitRoom implements Room {
	private List<Item> items;
	private Hero hero;
	
	public ExitRoom(List<Item> items,Hero hero) {
		Objects.requireNonNull(items, "List is null"); //hero can be null
		this.items = new ArrayList<>(items);
		this.hero = hero;
	}
	
	/**
	 * add an item on the list of items in the room
	 * @param item
	 */
	public void addItem(Item item) {
		Objects.requireNonNull(item);
		items.add(item);
	}
	
	/**
	 * remove an item from the list of item in the room
	 * @param Item
	 */
	public void removeItem(Item item) {
		Objects.requireNonNull(item);
		items.remove(item);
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
	
	/**
	 * get the list of items in the room
	 * @return list
	 */
	public List<Item> items() {
		return List.copyOf(items);
	}
	

}
