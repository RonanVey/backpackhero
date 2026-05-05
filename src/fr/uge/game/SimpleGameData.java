package fr.uge.game;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import fr.uge.backpack.Backpack;
import fr.uge.floor.EmptyRoom;
import fr.uge.floor.EnemyRoom;
import fr.uge.floor.Floor;
import fr.uge.floor.HealerRoom;
import fr.uge.floor.MerchantRoom;
import fr.uge.floor.Room;
import fr.uge.floor.TresorRoom;
import fr.uge.item.Armor;
import fr.uge.item.Item;
import fr.uge.item.ItemCreation;
import fr.uge.item.ItemInteraction;
import fr.uge.item.MagicObject;
import fr.uge.item.Malediction;
import fr.uge.item.ManaStone;
import fr.uge.item.MeleeWeapon;
import fr.uge.item.RangeWeapon;
import fr.uge.item.Shape;
import fr.uge.personnage.Enemy;
import fr.uge.personnage.Hero;

/**
 * class which represent the model of the game
 */
public class SimpleGameData {
	private Item selectedItem;
	private Item selectedItemInBackpack;
	private int roomX;
	private int roomY;
	private Hero hero;
	private Floor floor;
	private Fight currentFight;
	private boolean inCombat;
	private boolean inExtension;
	private int extensionP;
	private int lvlAttente;
	private Backpack backpack;
	private int currentFloor;
	private boolean inMalediction;
	private Malediction maledictionP;
	private int kRefuseMalediction;
	private boolean maledictionPenality;
	private int score;
	private List<Integer> hallOfFame;
	
	public SimpleGameData(Hero hero, Floor floor) {
		this.hero = hero;
		this.floor = floor;
		this.roomX = floor.startX();
		this.roomY = floor.startY();
		this.selectedItem = null;
		this.selectedItemInBackpack = null;
		this.currentFight = null;
		this.inCombat = false;
		this.extensionP = 0;
		this.lvlAttente = 0;
		this.backpack = hero.backpack();
		this.currentFloor = 1;
		this.inMalediction=false;
		this.maledictionP=null;
		this.kRefuseMalediction=0;
		this.maledictionPenality=false;
		this.score = 0;
		this.hallOfFame = new ArrayList<>();
		
	}
	
	/**
	 * getter for the selectedItem
	 * @return Item selectedItem
	 */
	public Item selectedItem() {
		return selectedItem;
	}
	
	/**
	 * getter for the selectedItemInBackpack
	 * @return Item selectedItemiInBackpack
	 */
	public Item selectedItemInBackpack() {
		return selectedItemInBackpack;
	}
	
	/**
	 * getter for the roomX
	 * @return int  roomX
	 */
	public int roomX() {
		return roomX;
	}
	
	/**
	 * getter for the roomY
	 * @return int roomY
	 */
	public int roomY() {
		return roomY;
	}
	/**
	 * getter for the hero
	 * @return Hero hero
	 */
	public Hero hero() {
		return hero;
	}
	
	/**
	 * getter for the floor
	 * @return Floor floor
	 */
	public Floor floor() {
		return floor;
	}
	
	/**
	 * getter for the inExtension
	 * @return boolean inExtension
	 */
	public boolean inExtension() {
		return inExtension;
	}
	
	/**
	 * getter for the imCombat
	 * @return boolean imCombat
	 */
	public boolean inCombat() {
		return inCombat;
	}
	
	/**
	 * getter for the backpack
	 * @return Backpack backpack
	 */
	public Backpack backpack() {
		return backpack;
	}
	
	/**
	 * getter for the currentRoom
	 * @return Room currentRoom
	 */
	public Room currentRoom() {
		return floor.getRoom(roomX, roomY);
	}
	
	/**
	 * getter for the currentFight
	 * @return Fight currentFight
	 */
	public Fight currentFight() {
		return currentFight;
	}
	
	/**
	 * setting the selectedItem
	 * @param Item selectedItem
	 */
	public void setSelectedItem(Item item) {//item can be null
		this.selectedItem = item;
	}
	
	/**
	 * setting the selectedItemInbackpack
	 * @param Item selectedItemInbackpack
	 */
	public void setSelectedItemInBackpack(Item item) {//item can be null
		this.selectedItemInBackpack = item;
	}
	
	
	/**
	 * getter for the inMalediction
	 * @return boolean inMalediction
	 */
	public boolean inMalediction() {
		return inMalediction;
	}
	
	/**
	 * getter for the maledictionP
	 * @return Malediction maledictionP
	 */
	public Malediction maledictionP() {
		return maledictionP;
	}
	
	/**
	 * getter for the kRefuseMalediction
	 * @return int kRefuseMalediction
	 */
	public int kRefuseMalediction() {
		return kRefuseMalediction;
	}
	
	/**
	 * getter for the maledictionPenality
	 * @return boolean maledictionPenality
	 */
	public boolean maledictionPenality() {
		return maledictionPenality;
	}
	
	private void updateCombatStatus() {
		if (currentRoom() instanceof EnemyRoom ennR && !ennR.enemies().isEmpty()) {
			currentFight = new Fight(hero, ennR);
			this.inCombat = true;
		}
		else {
			currentFight = null;
			this.inCombat = false;
		}
	}
	
	/**
	 * moving the hero
	 * @param int l
	 * @param int c
	 */
	public boolean moveHero(int l, int c) {
		if (inCombat)
			return false;
		boolean mapClick = floor.canReach(roomX, roomY, l, c);
		if (mapClick) {
			currentRoom().removeHero();
			floor.getRoom(l, c).addHero(hero);
			this.roomX = l;
			this.roomY = c;
			updateCombatStatus();
			return true;
		}
		return false;
	}
	/**
	 * placing the item in the backpack
	 * @param Item item
	 * @param int l
	 * @param int c
	 * @return boolean
	 */
	public boolean placeItemInBackpack(Item item,int l, int c) {
		Objects.requireNonNull(item);
		if (hero.backpack().place(item,l,c) == 1) {
			currentRoom().removeItem(item);
			hero.goldFromBackpack();
			return true;
		}
		return false;
	}
	/**
	 * dropping the item from the backpack to the list of items in the floor
	 * @param Item item
	 * @return boolean
	 */
	public boolean dropItemFromBackpack(Item item) {//item can be null here
		if (item instanceof Malediction) {
			return false;
		}
		if (item != null) {
			hero.backpack().remove(item);
			hero.goldFromBackpack();
			currentRoom().addItem(item);
			return true;
		}
		return false;
	}
	
	/**
	 * applying the rotation on the item in the list of items of the room
	 */
	public void rotationItem() {
		for (var item: currentRoom().items()) {
			if (!(item instanceof Malediction))
				item.shape().rotation();
		}
	}
	
	/**
	 * extension of the backpack
	 * @param int l
	 * @param int c
	 * @return boolean
	 */
	public boolean extensionBackpack(int l, int c) {
		if (!inExtension)
			return false;
		if (l>=0 && l < hero.backpack().ligne() && c>=0 && c< hero.backpack().colonne()) {
			if (hero.backpack().getBackTrue(l, c)==false && hero.backpack().backTrueClose(l, c)) {
				hero.backpack().extensionBackpack(l, c);
				extensionP--;
			}
			if (extensionP==0) 
				inExtension=false; 	
			return  true;
		}
		return false;
	}
	
	/**
	 * healing the hero
	 * @return boolean 
	 */
	public boolean healHero() {
		Room current = currentRoom();
		if (current instanceof HealerRoom healerRoom) {
			if (healerRoom.canHeal() && hero.HP() < hero.HPmax()) {
				hero.heal(healerRoom.heal());
				healerRoom.cantHeal();
				return true;
			}
		}
		return false;
	}
	/**
	 * using manaStone
	 * @param ManaStone stone
	 * @return boolean
	 */
	public boolean useManaStone(ManaStone stone) {
		Objects.requireNonNull(stone);
		if (currentFight== null)
			return false;
		currentFight.useManaStone(stone);
		selectedItemInBackpack = null;
		return true;
	}
	
	/**
	 * opening a chest and putting the loot in the list of item in the room
	 * @return boolean
	 */
	public boolean openChest() {
		Room current = currentRoom();
		if (current instanceof TresorRoom tresorRoom) {
			if (!tresorRoom.isOpen()) {
				tresorRoom.openTresor();
				tresorRoom.newLoots(new ArrayList<>(List.of(ItemCreation.randomItem(currentFloor),ItemCreation.randomItem(currentFloor),ItemCreation.randomItem(currentFloor))));
				int randomGold =  (3 + (int)(Math.random() * 4 ));
				int value = randomGold + 3 * (currentFloor - 1);
				hero.backpack().updateGold(value);
				hero.goldFromBackpack();
				tresorRoom.newItems(tresorRoom.loot());
				tresorRoom.lootRemoveAll();
				return true;
			}
		}
		return false;
	}
	
	
	/**
	 * buying an item from the merchantRoom
	 * @return boolean
	 */
	public boolean buyItem(Item item) {//item can be null
		Room current = currentRoom();
		if (current instanceof MerchantRoom merchantRoom) {
			if (hero.gold() >= item.price()) {
				
				hero.backpack().updateGold(-item.price());
				hero.goldFromBackpack();
				merchantRoom.addItem(item);
				merchantRoom.removeMerchandise(item);
				
				return true;
			}
		}
		return false;
	}
	
	/**
	 * using the Armor
	 * @param Armor armor
	 * @return boolean
	 */
	public boolean useArmor(Armor armor) {//armor can be null
		if (currentFight == null)
			return false;
		int baseProtection = armor.protection();
		int bonusProtection = ItemInteraction.getProtectionBonus(armor,backpack);
		int totalProtection = baseProtection + bonusProtection;
		if (currentFight.useArmor(armor,totalProtection)) {
			selectedItemInBackpack = null;
			return true;
		}
		return false;
	}
	

	/**
	 * attacking an enemy
	 * @param Item item
	 * @param Enemy enn
	 * @return boolean
	 */
	public boolean attackEnemy(Item item, Enemy enn) {
		Objects.requireNonNull(item);
		Objects.requireNonNull(enn);
		if (currentFight == null)
			return false;
		int baseDamage = 0;
		if (item instanceof MeleeWeapon w)
			baseDamage = w.damage();
		else if (item instanceof RangeWeapon w)
			baseDamage = w.damage();
		int damageBonus = ItemInteraction.getDamageBonus(item, backpack);
		int totalDamage = baseDamage + damageBonus;
		int res = currentFight.attackEnemy(item, enn,totalDamage);
		
		if (res != -1) {
			handleFightResult(res);
			selectedItemInBackpack = null;
			return true;
		}
		return false;
	}
	/**
	 * using a magic object
	 * @param MagicObject magic
	 * @param Enemy enn
	 * @return boolean
	 */
	public boolean useMagicObject(MagicObject magic, Enemy enn) {
		Objects.requireNonNull(magic);
		Objects.requireNonNull(enn);
		if (currentFight == null)
			return false;
		int baseDamage = magic.damage();
		int bonusDamage = ItemInteraction.getDamageBonus(magic,backpack);
		int totalDamage = baseDamage + bonusDamage;
		int res = currentFight.useMagicObject(magic, enn,totalDamage);
		if (res != -1) {
			handleFightResult(res);
			selectedItemInBackpack = null;
			return true;
		}
		return false;
	}
	
	private void handleFightResult(int res) {
		if (res == 1) {
			lvlAttente++;
		}
		if (currentFight != null && currentFight.enemies().isEmpty()) {
			hero.resetEnergy();
			hero.resetProtection();
			hero.removeMana();
			if (lvlAttente >= 1) {
				inExtension = true;
				extensionP = lvlAttente*3;
				lvlAttente = 0;
			}
	
			var loot = new ArrayList<Item>();
			loot.add(ItemCreation.randomItem(currentFloor));
			int randomMalediction = (int)(Math.random()*3)+1;
			Malediction m = new Malediction(Shape.randomShape());
			if (randomMalediction == 1) {
				
				this.maledictionP=m;
				this.inMalediction=true;	
			}

			
			if (!backpack.canPlaceMalediction(m)) {
				IO.println("no space for malediction u lose  " + (kRefuseMalediction() + 1) + " HP");
				refuseMalediction();
			}
			
			if (maledictionPenality) {
				hero.resetEnergyMaxMalediction();
			}
			maledictionPenality = false;
			EmptyRoom emptyR = new EmptyRoom(loot,null);
			emptyR.addHero(hero);
			floor.enemyToEmptyRoom(roomX, roomY, emptyR);
			this.score += currentFight.score();
			currentFight = null;
			this.inCombat = false;
		}
	}
	
	/**
	 * ending the turn in currentFight
	 */
	public void endTurn() {
		if (currentFight != null) {
			currentFight.endTurn();
		}
	}
	
	/**
	 * handling the end of the game,score
	 * @param Hero hero
	 */
	public void handleEndGame(Hero hero) {
		score += hero.HP()<= 0? 0:hero.HP(); // Ajout des HP du heros dans le score
		score += hero.backpack().itemOrigins().keySet().stream().mapToInt(Item::price).sum();
		this.hallOfFame = saveScore();
	}
	
	/**
	 * updating the nextFloor and adding score for going to another score
	 */
	public void nextFloor() {
		currentFloor++;
		score+= 100;
		floor.currentFloorUp();
		currentRoom().removeHero();
		this.roomX = floor.startX();
		this.roomY = floor.startY();
		if (currentFloor == 1)
			floor.initializeFloor1();
		else if (currentFloor == 2) 
			floor.initializeFloor2();
		else if (currentFloor == 3) 
			floor.initializeFloor3();
		else {
			floor.endingFloor();
			score += hero.HP();
			score += hero.backpack().itemOrigins().keySet().stream().mapToInt(Item::price).sum();
			saveScore();
		}
		floor.getRoom(roomX, roomY).addHero(hero);
		currentFight = null;
		inCombat = false;
		selectedItem = null;
		selectedItemInBackpack = null;
		
	}
	
	/**
	 * placing the malediction 
	 * @param int l
	 * @param int c
	 * @return boolean
	 */
	public boolean placeMalediction(int l,int c) {
		if (!inMalediction) {
			return false;
		}
		Item maledictionExist = backpack.getBackItem(l, c);
		if (maledictionExist instanceof Malediction ) {
			return false;
		}
		if (backpack.place(maledictionP, l, c)==1) {
			maledictionP=null;
			inMalediction=false;
			return true;
		}
		return false;
	}
	
	/**
	 * handling the malediction if we dont want it 
	 * @return boolean
	 */
	public boolean refuseMalediction() {
		if (!inMalediction) {
			return false;
		}
		int k = kRefuseMalediction+1;
		hero.takeDmg(k);
		kRefuseMalediction++;
		maledictionP=null;
		inMalediction=false;
		return true;
		
	}
	
	/**
	 * check if we have a malediction in the backpack
	 */
	public boolean hasMaledictionInBp() {
		for (var item:backpack.itemOrigins().keySet()) {
			if (item instanceof Malediction) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * removing the malediction from the backpack
	 * @return boolean
	 */
	public boolean removeMalediction() {
		if (maledictionPenality) {
			return false;
		}
		for (var item:backpack.itemOrigins().keySet()) {
			if (item instanceof Malediction m) {
				backpack.remove(m);
				maledictionPenality = true;
				hero.maledictionEnergyMax();
				return true;
			}
		}
		return false;
	}
	
	/**
	 * check if we can remove the malediction
	 * @return boolean
	 */
	public boolean canRemoveMalediction() {
		return hasMaledictionInBp() && !maledictionPenality() && !inCombat();
	}
	/**
	 * getter for the score
	 * @return int score
	 */
	public int score() {
		return score;
	}
	
	private List<Integer> saveScore() {
    Path path = Path.of("scores.txt");

    try {
        List<Integer> scores;
        if (Files.exists(path)) {
        	scores = Files.readAllLines(path).stream()
        	.map(Integer::parseInt)
          .toList();
        }
        else
        	scores = List.of();
        List<Integer> top = Stream.concat(scores.stream(), Stream.of(score))
          .sorted(Comparator.reverseOrder())
          .limit(3)
          .toList();
        try (var writer = Files.newBufferedWriter(path)) {
        	for (int s : top) {
        		writer.write(Integer.toString(s));
        		writer.newLine();
        	}
        }
       
       return top; 
    } catch (IOException e) {
        System.err.println("Erreur sauvegarde score : " + e.getMessage());
    }
    return List.of();
	}
	
	/**
	 * getter for the currentFloor
	 * @return int currentFloor
	 */
	public int currentFloor() {
		return currentFloor;
	}
	
	/**
	 * getter for the hall of fame
	 * @return List<Integer> hallOfFame
	 */
	public List<Integer> hallOfFame(){
		return List.copyOf(hallOfFame);
	}
}
