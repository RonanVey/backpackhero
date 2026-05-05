package fr.uge.floor;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import fr.uge.item.Item;
import fr.uge.personnage.Enemy;
import fr.uge.personnage.Hero;

/**
 * this class implements enemyRoom
 */
public class EnemyRoom implements Room {
	private ArrayList<Enemy> enemies;
	private List<Item> items;
	Hero hero;
	
	public EnemyRoom(ArrayList<Enemy> enemies,List<Item> items,Hero hero) {
		Objects.requireNonNull(enemies,"enemies is null");
		//hero can be null here
		Objects.requireNonNull(items,"items is null");
		this.enemies = enemies;
		if (enemies.isEmpty()) 
			throw new IllegalArgumentException("There can't be no enemy");
		
		this.items = new ArrayList<>(items);
		this.hero = hero;
		
	}

	/**
	 * get the enemy based on coord
	 * @param float px
	 * @param float py
	 * @return an enemy
	 */
	public Enemy enemyAt(float px, float py) {
    int decalage = 0;
    for (Enemy enemy : enemies) {
      float x = 1200 + decalage;
      float y = 700;
      float width = 250; // width enemy (en quelque sorte l'hitbox)
      float height = 300; // height enemy

      if (px >= x && px <= x + width && py >= y && py <= y + height) {
        return enemy; 
      }

      decalage += 300;
    }
    return null;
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
	 * get the list of  enemy in the room
	 * @return list d'enemy
	 */
	public List<Enemy> enemies() {
		return List.copyOf(enemies);
	}
	
	/**
	 * remove the enemy from the room
	 * @param enemy
	 * 
	 */
	public void removeEnemy(Enemy enemy) {
		Objects.requireNonNull(enemy, "Enemy is null");
		enemies.remove(enemy);
	}
	
}
