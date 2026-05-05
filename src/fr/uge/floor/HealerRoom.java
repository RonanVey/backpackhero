package fr.uge.floor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import fr.uge.item.Item;
import fr.uge.personnage.Hero;
/**
 *implements healer room
 * 
 */
public class HealerRoom implements Room {
	private int heal;
	private List<Item> items;
	private Hero hero;
	boolean canHeal;
	
	public HealerRoom(int heal,int price,List<Item> items,Hero hero){ //hero can be null
		if (heal<=0) {
			throw new IllegalArgumentException("Heal must be >=0");
		}
		if (price<0) {
			throw new IllegalArgumentException("price must be >0");
		}
		Objects.requireNonNull(items,"list is null");
		this.heal = heal;
		this.items = new ArrayList<>(items);
		this.hero = hero;
		this.canHeal=true;
	}

	/**
	 * return the heal from the room
	 * return int heal
	 */
	public int heal() {
		return heal;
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
	 * return boolean if we can still heal
	 * @return boolean
	 */
	public boolean canHeal() {
		return canHeal;
	}
	
	/**
	 * return a boolean if we cant heal
	 * @return boolean
	 */
	public void cantHeal() {
		this.canHeal=false;
	}

}
