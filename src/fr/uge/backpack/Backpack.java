package fr.uge.backpack;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import fr.uge.item.Arrow;
import fr.uge.item.Gold;
import fr.uge.item.Item;
import fr.uge.item.Malediction;
import fr.uge.item.Point;

/**
 * this class do the backpack
 */
public class Backpack {
	private final int ligne;
	private final int colonne;
	private final Item[][] backpack;
	private final boolean[][] backtrue;
	private final Map<Item, Point> itemOrigins = new HashMap<>();

	
	public Backpack(int ligne,int colonne) {
		this.colonne=colonne;
		this.ligne=ligne;
		this.backpack=new Item[ligne][colonne];
		this.backtrue=new boolean[ligne][colonne];
		
	}
	
	/**
	 * this method give us the value of backtrue
	 * @param int x
	 * @param int y
	 * @return boolean 
	 */
	public boolean getBackTrue(int x, int y) {
	  if (x < 0 || x >= ligne)
	    throw new IllegalArgumentException("Valeur x interdite");
	  if (y < 0 || y >= colonne)
	    throw new IllegalArgumentException("Valeur y interdite");
		return backtrue[x][y];
	}
	
	/**
	 * gives us an item based of coord x y
	 * @param int x
	 * @param int y
	 * @return un item 
	 */
	public Item getBackItem(int x, int y) {
	   if (x < 0 || x >= ligne)
	      throw new IllegalArgumentException("Valeur x interdite");
	    if (y < 0 || y >= colonne)
	      throw new IllegalArgumentException("Valeur y interdite");
	  return backpack[x][y];
	}
	
	/**
	 * initialize the backpack
	 */
	public void initializeBp() {
		for (int i =0;i<ligne;i++) {
			for (int j =0;j<colonne;j++) {
				backtrue[i][j]=false;
			}	
		}
		for (int i = 0;i<3;i++) {
			for (int j=0;j<3;j++) {
				backtrue[i+1][j+2]=true;
			}
		}
	}
	
	/**
	 * it tells us if we are close to a case (from left right up and down)
	 * @param int x
	 * @param int y
	 */
	public boolean backTrueClose(int x,int y) {
		if (x>0 && backtrue[x-1][y]) {
			return true;
		}
		if (x<ligne - 1  && backtrue[x+1][y]) {
			return true;
		}
		if (y>0 && backtrue[x][y-1]) {
			return true;
		}
		if (y<colonne -1 && backtrue[x][y+1]) {
			return true;
		}
		return false;
	}
	
	/**
	 * transform a case from false to true
	 * @param int x
	 * @param int y	
	 */
	public void extensionBackpack(int x,int y) {
		if (backtrue[x][y]!=true ) {
			backtrue[x][y]=true;
		}
	}
	
	/**
	 * helps us find if there is an item or not
	 * @param int x
	 * @param int y
	 * @return boolean 
	 */
	public boolean checkIfPossible(int x ,int y ) {
		if (backpack[x][y]!=null || backtrue[x][y] == false) 
			return false;
		return true;
	}
	
	/**
	 * give us the line
	 * @return line 
	 */
	public int ligne() {
		return ligne;
	}
	
	/**
	 * give us the col
	 * @return col
	 */
	public int colonne() {
		return colonne;
	}
	
	/**
	 * check if we can put an item at these coord x y based on the shape
	 * @param un item
	 * @param int x
	 * @param int y
	 * @return boolean 
	 */
	public boolean checkIfAllArePossible(Item item,int x,int y) {
		Objects.requireNonNull(item,"item is null");
		for (Point p :item.shape().points()) {
			int x2 = x +  p.x();
			int y2 = y + p.y();
			if (!inLimit(x2,y2)) 
				return false;
			if (!checkIfPossible(x2,y2)) 
				return false;			
		}
		return true;
	}
	
	/**
	 * tells us if we are in the backpack (or outside)
	 * @param int x
	 * @param int y
	 * @return boolean
	 */
	public boolean inLimit(int x,int y) {
		if (x < 0 || x >= ligne|| y < 0 || y >= colonne) {
			return false;
		}
		return true;
	}
	
	/**
	 * place the item in the backpack
	 * @param item
	 * @param int x
	 * @param int y
	 * @return an int based of the result 
	 */
	public int place(Item item, int x, int y) {
		Objects.requireNonNull(item,"item is null");
		if (item instanceof Malediction malediction) {
			return placeMalediction(malediction,x,y);
		}
    if (!checkIfAllArePossible(item, x, y)) 
    	return 0;
    
    for (Point p : item.shape().points()) {
    	int x2 = x + p.x();
      int y2 = y + p.y();
      backpack[x2][y2] = item; 
    }
    itemOrigins.put(item, new Point(x, y));
    return 1;
	}
	
	/**
	 *put a malediction in the backpack
	 * @param Malediction
	 * @param int x
	 * @param int y
	 * @return int
	 */
	private int placeMalediction(Malediction malediction, int x, int y) {
		Objects.requireNonNull(malediction);
		if (!canPlaceMaledictionAt(malediction,x,y)) {
			return 0;
		}
		for (var p :malediction.shape().points()) {
			int x2 = x + p.x();
			int y2 = y+p.y();
			if (!inLimit(x2,y2)) {
				return 0;
			}
			if (!backtrue[x2][y2]){
				return 0;
			}
		}
		 Set<Item> toRemove = new HashSet<>();

			for (var p :malediction.shape().points()) {
				int x2  = x + p.x();
				int y2 = y + p.y();
				Item removedItem = backpack[x2][y2];
				if (removedItem!=null) {
					toRemove.add(removedItem);
			}
				
		}
			for (Item item:toRemove) {
				remove(item);
			}
			for (var p : malediction.shape().points()) {
				int x2  = x + p.x();
				int y2 = y + p.y();
				backpack[x2][y2]= malediction;
			}
			itemOrigins.put(malediction, new Point(x,y));
		return 1;
	}

	/**
	 * remove an item from the backpack
	 * @param item
	 */
	public void remove(Item item) {
		Objects.requireNonNull(item,"item is null");
		for (int i = 0; i < ligne; i++) {
			for (int j = 0; j < colonne; j++) {
				if (backpack[i][j] == item) {
					backpack[i][j] = null;
				}
			}
		}
		itemOrigins.remove(item);
	}

	/**
	 * print the backpack
	 */
	public void afficheBackpack() {
		for (int i = 0; i < ligne; i++) {
			for (int j = 0; j < colonne; j++) {

				if (!backtrue[i][j]) {
	        
					IO.print("false | ");
				}
				else if (backpack[i][j] != null) {
	            
					IO.print(backpack[i][j].name() + " | ");
				}
				else {
	            
					IO.print(". | ");
				}
			}
			IO.println("");
		}
	}
	
	/**
	 * tells us if the backpack contains the item
	 * @param Item
	 * @return boolean
	 */
	public boolean contains(Item item) {
		Objects.requireNonNull(item,"item is null");
		for (int i = 0; i < ligne; i++) {
			for (int j = 0; j < colonne; j++) {
				if (backpack[i][j] == item) {
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * gives us the origin of the item
	 * @param Item
	 * @return  Point
	 */
	public Point getItemOrigin(Item item) {
		Objects.requireNonNull(item,"item is null");
		return itemOrigins.get(item);
	}
	/**
	 * gives us the array of items in the backpack
	 * @return array
	 */
	public Item[][] getItems(){
		return backpack;
	}
	
	/**
	 *give us the map of itemorigins
	 * @return copy of itemOrigins
	 */
	public Map<Item, Point> itemOrigins(){
		return Map.copyOf(itemOrigins);
	}
	
	
	/**
	 * tells us if the bourse is in the backpack if yes we can increase the amount in the bourse
	 * @param int montant
	 * @return boolean
	 */
	public boolean updateGold(int amount) {
		for (var item:itemOrigins().keySet()) {
			if (item instanceof Gold gold) {
				gold.addGold(amount);
				return true;
			}
		}
		return false;
	}
	
	/**
	 *check if there is an arrow in the backpack
	 * @return un boolean
	 */
	public boolean hasArrow() {
		for (var item:itemOrigins().keySet()) {
			if (item instanceof Arrow) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * it uses an arrow from the backpack
	 * 
	 */
	public void useArrow() {
		for (var item:itemOrigins().keySet()) {
			if (item instanceof Arrow) {
				remove(item);
				return;
				}
			}
	}
	
	/**
	 * helps us find the number of emptycase in the backpack
	 * @return int number of case
	 */
	public int emptyCase() {
		int count = 0;
		for (int i = 0 ; i < ligne ; i++) {
			for (int j = 0 ; j < colonne ; j++) {
				if (backtrue[i][j] == true && backpack[i][j]== null)
					count++;
			}
		}
		return count;
	}
	
	/**
	 * helps us know if we can place a malediction
	 * @param a malediction
	 */
	public boolean canPlaceMalediction(Malediction mal) {
		Objects.requireNonNull(mal);
    for (int i = 0; i < ligne(); i++) {
        for (int j = 0; j < colonne(); j++) {
            if (canPlaceMaledictionAt(mal,i,j)) 
                return true;
        }
    }
    return false;
	}
	
	/**
	 * tells us if we can place a malediction based on x y 
	 * @param a malediction
	 * @param int x
	 * @param int y
	 * @return a boolean
	 */
	public boolean canPlaceMaledictionAt(Malediction mal,int x , int y) {
		Objects.requireNonNull(mal);
		for (var p : mal.shape().points()) {
			int x2 = x + p.x();
			int y2 = y +p.y();
			if (!inLimit(x2,y2)) {
				return false;
			}
			Item existMalediction = backpack[x2][y2];
			if (existMalediction instanceof Malediction) {
				return false;
			}
			 if (!backtrue[x2][y2]) {
				 return false; 
			 }
			
		}
		return true;
		
	}
	

}
