package fr.uge.floor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import fr.uge.item.Item;
import fr.uge.personnage.Hero;
/**
 * A class which implements the mysteryRoom
 * 
 */
public class MysteryRoom implements Room{
	private String mystere;
	private List<Item> items;
	private Hero hero;
	
	public MysteryRoom(String mystere,List<Item> items, Hero hero) {//hero can be null
		 Objects.requireNonNull(mystere, "mystere is null");
		 Objects.requireNonNull(items, "List is null");
		 this.mystere = mystere;
		 this.items =new ArrayList<>(items);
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
