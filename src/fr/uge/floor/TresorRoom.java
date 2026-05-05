package fr.uge.floor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import fr.uge.item.Item;
import fr.uge.personnage.Hero;
/**
 * class which implements tresorRooms
 *
 */
public class TresorRoom implements Room {
	private List<Item> loot;
	private List<Item> items;
	private Hero hero;
	private boolean isOpen;
	public TresorRoom(){ //hero can be null
		this.loot = new ArrayList<>();
		this.items = new ArrayList<>();
		this.hero = null;
		this.isOpen=false;
	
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
	 * return the list of loot 
	 * @return list
	 */
	public List<Item> loot(){
		return loot;
	}
	
	/**
	 * remove all items
	 */
	public void lootRemoveAll() {
		loot.clear();
	}
	
	/**
	 * modifiy the list of item in the room
	 * @param list of item
	 */
	public void newItems(List<Item> newItems) {
		Objects.requireNonNull(newItems);
		this.items = new ArrayList<>(newItems);
	}
	
	/**
	 * modifiy the list of item in the room
	 * @param list of item
	 */
	public void newLoots(List<Item> newLoots) {
		Objects.requireNonNull(newLoots);
		this.loot=new ArrayList<>(newLoots);
	}

	/**
	 * check if the chest is already open
	 * @return isOpen
	 */
	public boolean isOpen() {
		return isOpen;
	}
	
	/**
	 *open the chest
	 * 
	 */
	public void openTresor() {
		this.isOpen=true;
	}

}
