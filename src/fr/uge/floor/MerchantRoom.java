package fr.uge.floor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import fr.uge.item.Item;
import fr.uge.item.ItemCreation;
import fr.uge.personnage.Hero;
/**
 * do the  MerchantRoom
 * 
 */
public class MerchantRoom implements Room{
	private List<Item> merchandise = new ArrayList<>();
	private List<Item> items = new ArrayList<>();
	private Hero hero;
	
	public MerchantRoom(int currentFloor,Hero hero){
		Objects.requireNonNull(items, "List is null");
		this.hero = hero;
    for (int i = 0; i < 3; i++) {
      merchandise.add(ItemCreation.randomItem(currentFloor));
  }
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
	
	/**
	 * get the list of items(merchandise)
	 * @return list of item
	 */
	public List<Item> merchandise(){
		return List.copyOf(merchandise);
	}
	
	/**
	 * remove item from the list of merchandise
	 * @param item
	 */
	public void removeMerchandise(Item item) {
		Objects.requireNonNull(item);
		merchandise.remove(item);
	}


}
