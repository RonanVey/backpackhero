package fr.uge.floor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import fr.uge.item.Arrow;
import fr.uge.item.Axe;
import fr.uge.item.Bow;
import fr.uge.item.Gold;
import fr.uge.item.ManaStone;
import fr.uge.item.Passif;
import fr.uge.item.Rarity;
import fr.uge.item.Shape;
import fr.uge.item.Shield;
import fr.uge.item.Sword;
import fr.uge.item.Wand;
import fr.uge.personnage.FrogWizard;
import fr.uge.personnage.Hero;
import fr.uge.personnage.LivingShadow;
import fr.uge.personnage.QueenBee;
import fr.uge.personnage.StatusEffect;


/**
 * this class helps us create the different floor
 */
public class Floor {
	int ligne=5;
	int colonne=11;
	private final Room[][] rooms = new Room[ligne][colonne];
	Hero hero;
	int startX;
	int startY;
	private int currentFloor=1;
	
	public Floor (Hero hero,int startX,int startY) {
		this.hero = hero;
		this.startX = startX;
		this.startY = startY;
	}
	
	/**
	 * create the first floor
	 */
	public void initializeFloor1() {
	  for (int i = 0 ; i < ligne ; i++) {
	    for (int j = 0 ; j < colonne ; j++) {
	      rooms[i][j] = new Wall(null,null);
	    }
	  }
	  rooms[2][0] = new EntryRoom(hero,List.of(new Sword("SwordCommon",Shape.rectangle(3, 1),1,30,Rarity.COMMON,Passif.NONE,StatusEffect.NONE),new Gold(),new ManaStone(1,(Shape.rectangle(1, 1))),new Wand("Wand",Shape.rectangle(2, 1),1,10,Rarity.COMMON,Passif.NONE),new Shield("Shield",Shape.rectangle(2,2),3,1,Rarity.COMMON,Passif.EMPTY_CASE_BONUS)));
	  rooms[2][1] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[2][2] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[2][3] = new EnemyRoom(new ArrayList<>(List.of(new LivingShadow())),List.of(),null);
	  rooms[2][4] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[1][4] = new HealerRoom(10,20,new ArrayList<>(),null);
	  rooms[3][4] = new MerchantRoom(currentFloor,null);
	  rooms[1][5] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[0][5] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[0][6] = new EnemyRoom(new ArrayList<>(List.of(new LivingShadow(),new LivingShadow())),List.of(),null);
	  rooms[2][5] = new EnemyRoom(new ArrayList<>(List.of(new LivingShadow(),new LivingShadow())),List.of(),null);
	  rooms[0][7] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[0][8] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[0][9] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[0][10] = new ExitRoom(new ArrayList<>(),null);
	  rooms[1][8] = new TresorRoom();
	  rooms[3][1] = new TresorRoom();
	  
	}
	
	/**
	 * create the second floor
	 */
	public void initializeFloor2() {
	  for (int i = 0 ; i < ligne ; i++) {
	    for (int j = 0 ; j < colonne ; j++) {
	      rooms[i][j] = new Wall(null,null);
	    }
	  }
	  rooms[2][0] = new EntryRoom(hero,new ArrayList<>());
	  rooms[2][1] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[2][2] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[2][3] = new EnemyRoom(new ArrayList<>(List.of(new FrogWizard())),List.of(),null);
	  rooms[2][4] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[2][5] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[2][7] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[2][8] = new EnemyRoom(new ArrayList<>(List.of(new FrogWizard())),List.of(),null);
	  rooms[2][6] = new EnemyRoom(new ArrayList<>(List.of(new FrogWizard())),List.of(),null);
	  rooms[2][9] = new ExitRoom(new ArrayList<>(),null);
	  rooms[1][2] = new HealerRoom(10,20,new ArrayList<>(),null);
	  rooms[3][2] = new TresorRoom();
	  rooms[1][5] = new TresorRoom();
	  rooms[3][5] = new MerchantRoom(currentFloor,null);
	}
	
	/**
	 *create the third floor
	 */
	public void initializeFloor3() {
	  for (int i = 0 ; i < ligne ; i++) {
	    for (int j = 0 ; j < colonne ; j++) {
	      rooms[i][j] = new Wall(null,null);
	    }
	  }
	  rooms[2][0] = new EntryRoom(hero,new ArrayList<>());
	  rooms[2][1] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[2][2] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[2][3] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[1][3] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[1][4] = new EnemyRoom(new ArrayList<>(List.of(new QueenBee())),List.of(),null);
	  rooms[1][5] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[0][5] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[0][6] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[0][7] = new EnemyRoom(new ArrayList<>(List.of(new QueenBee())),List.of(),null);
	  rooms[0][8] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[1][8] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[2][8] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[3][8] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[4][8] = new EmptyRoom(new ArrayList<>(),null);
	  rooms[4][7] = new EnemyRoom(new ArrayList<>(List.of(new QueenBee())),List.of(),null);
	  rooms[4][6] = new ExitRoom(new ArrayList<>(),null);
	  rooms[1][2] = new MerchantRoom(currentFloor,null);
	  rooms[3][2] = new HealerRoom(10,20,new ArrayList<>(),null);
	  rooms[2][5] = new TresorRoom();
	  rooms[2][9] = new TresorRoom();
	}
	
	/**
	 *create the final floor
	 */
	public void endingFloor() {
	  for (int i = 0 ; i < ligne ; i++) {
	    for (int j = 0 ; j < colonne ; j++) {
	      rooms[i][j] = new EmptyRoom(new ArrayList<>(),null);
	    }
	    rooms[2][0] = new EntryRoom(hero,new ArrayList<>());
	  }
	}
	
	/**
	 * helps us get the room
	 * @param coord x
	 * @param coord y
	 * @return a room
	 */
	public Room getRoom(int x,int y) {
		if (x < 0 || x >= ligne || y < 0 || y >= colonne )
			throw new IllegalArgumentException("wrong coord");
	  return rooms[x][y];
	}
	
	/**
	 * get the line
	 * @return int line
	 */
	public int ligne() {
	  return ligne;
	}
	
	/**
	 * get the col
	 * @return int col
	 */
	public int colonne() {
	  return colonne;
	}
	
	/**
	 * gives us startX
	 */
	public int startX() {
		return startX;
	}
	
	/**
	 * gives us startY
	 */
	public int startY() {
		return startY;
	}
	
	/**
	 * helps us find if we can reach a certain case
	 * @param coord x from the start
	 * @param coord y from the start
	 * @param coord x where we want to go
	 * @param coord y where we want to go
	 */
	public boolean canReach(int startX,int startY,int endX,int endY) {
		boolean[][] visited = new boolean[ligne][colonne];
		return dfsPath(this,startX,startY,endX,endY,visited);
	}
	
	/**
	 * dfs search
	 * @param un floor
	 * @param coord x
	 * @param coord y
	 * @param coord x where we want to go
	 * @param coord y where we want to go
	 * @param array already visited
	 */
	public boolean dfsPath(Floor f,int x ,int y, int ex,int ey, boolean[][] visited) {
		
		Objects.requireNonNull(f);
		Objects.requireNonNull(visited);
		//fin on est arriver a destination
		if (x==ex && y==ey) {
			return true;
		}
		//verifie que la case a été visité por eviter bcle infini
		if (visited[x][y]==true) {
			return false;
		}
		//si on a visiter on la marque comme true
		visited[x][y]=true;
		
		//on definit les 4 directio nou aller
		int [][] direction = {{-1,0},{1,0},{0,-1},{0,1}}; // dans l'ordre haut bas gauche droite
		for (int[] d : direction) {
			// on prend les coordonnée x et y et on verifie tout  les directions
			int prochX = x + d[0];
			int prochY = y + d[1];
			// ON RESTE DANS LES LIMITES 
			if (prochX <0 || prochX >= f.ligne() || prochY< 0 || prochY >= f.colonne()) {
				continue;
			}
			//on accede a la prochaine room 
			Room prochRoom = f.getRoom(prochX, prochY);
			//on veut pas aller sur les Wall
			if (prochRoom instanceof Wall) {
				continue;
			}
			// ON PEUX ALLER DANS ENNEMEI ROOM MAIS ATTENTION PAS PLUS LOINS 
			if (prochRoom instanceof EnemyRoom && !(prochX == ex && prochY == ey))
				continue;
			// sio sa permet atteindre la cible on renvoie et on explore les chemins aussi 
			if (dfsPath(f,prochX,prochY,ex,ey,visited))
				return true;
		}
		return false;
	}
	
	/**
	 * transform an enemyRoom in an emptyRoom
	 * @param x
	 * @param y
	 * @param une emptyRoom
	 */
	public void enemyToEmptyRoom(int x,int y, Room emptyRoom) {
		Objects.requireNonNull(emptyRoom);
		rooms[x][y] = emptyRoom;
	}
	
	/**
	 * increase the currentFloor of 1
	 */
	public int currentFloorUp() {
		return currentFloor++;
	}
	


}
