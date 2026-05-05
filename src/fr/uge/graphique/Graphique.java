package fr.uge.graphique;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import javax.imageio.ImageIO;

import fr.uge.backpack.Backpack;
import fr.uge.floor.EmptyRoom;
import fr.uge.floor.EnemyRoom;
import fr.uge.floor.EntryRoom;
import fr.uge.floor.ExitRoom;
import fr.uge.floor.Floor;
import fr.uge.floor.HealerRoom;
import fr.uge.floor.MerchantRoom;
import fr.uge.floor.MysteryRoom;
import fr.uge.floor.Room;
import fr.uge.floor.TresorRoom;
import fr.uge.floor.Wall;
import fr.uge.item.Arrow;
import fr.uge.item.Axe;
import fr.uge.item.Bow;
import fr.uge.item.Gold;
import fr.uge.item.Helmet;
import fr.uge.item.Item;
import fr.uge.item.Key;
import fr.uge.item.Malediction;
import fr.uge.item.ManaStone;
import fr.uge.item.Shape;
import fr.uge.item.Shield;
import fr.uge.item.Sword;
import fr.uge.item.Wand;
import fr.uge.personnage.Enemy;
import fr.uge.personnage.FrogWizard;
import fr.uge.personnage.Hero;
import fr.uge.personnage.LivingShadow;
import fr.uge.personnage.QueenBee;
import fr.uge.personnage.StatusEffect;


/**
 *  class for graphic part of the game, all the drawing method are in this class
 */
public class Graphique {
	private BufferedImage swordImg[] = new BufferedImage[4];
	private BufferedImage axeImg[] = new BufferedImage[4];
	private BufferedImage bowImg[] = new BufferedImage[4];
	private BufferedImage helmetImg[] = new BufferedImage[4];
	private BufferedImage shieldImg[] = new BufferedImage[4];
	private BufferedImage wandImg[] = new BufferedImage[4];
	private BufferedImage swordImgBleed[]= new BufferedImage[4];
	private BufferedImage swordImgFreeze[]= new BufferedImage[4];
	private BufferedImage swordImgWeaken[]= new BufferedImage[4];
	private BufferedImage axeImgBleed[]= new BufferedImage[4];
	private BufferedImage axeImgFreeze[]= new BufferedImage[4];
	private BufferedImage axeImgWeaken[]= new BufferedImage[4];
	private BufferedImage manaStoneImg;
	private BufferedImage keyImg;
	private BufferedImage heroImg;
	private BufferedImage background;
	private BufferedImage queenbee;
	private BufferedImage frogwizard;
	private BufferedImage livingshadow;
	private BufferedImage goldBagImg;
	private BufferedImage arrowImg;
	public Graphique() throws IOException {
	    
	  swordImg[0] = ImageIO.read(getClass().getResource("/images/sword.png"));
	  swordImg[1] = ImageIO.read(getClass().getResource("/images/sword1.png"));
	  swordImg[2] = ImageIO.read(getClass().getResource("/images/sword2.png"));
	  swordImg[3] = ImageIO.read(getClass().getResource("/images/sword3.png"));
	  
	  axeImg[0] = ImageIO.read(getClass().getResource("/images/axe.png"));
	  axeImg[1] = ImageIO.read(getClass().getResource("/images/axe1.png"));
	  axeImg[2] = ImageIO.read(getClass().getResource("/images/axe2.png"));
	  axeImg[3] = ImageIO.read(getClass().getResource("/images/axe3.png"));
	  
	  
	  bowImg[0] = ImageIO.read(getClass().getResource("/images/bow.png"));
	  bowImg[1] = ImageIO.read(getClass().getResource("/images/bow1.png"));
	  bowImg[2] = ImageIO.read(getClass().getResource("/images/bow2.png"));
	  bowImg[3] = ImageIO.read(getClass().getResource("/images/bow3.png"));
	  
	  helmetImg[0] = ImageIO.read(getClass().getResource("/images/helmet.png"));
	  helmetImg[1] = ImageIO.read(getClass().getResource("/images/helmetright.png"));
	  helmetImg[2] = ImageIO.read(getClass().getResource("/images/helmetinverse.png"));
	  helmetImg[3] = ImageIO.read(getClass().getResource("/images/helmetleft.png"));
	  
	  shieldImg[0] = ImageIO.read(getClass().getResource("/images/shield.png"));
	  shieldImg[1] = ImageIO.read(getClass().getResource("/images/shield1.png"));
	  shieldImg[2] = ImageIO.read(getClass().getResource("/images/shield2.png"));
	  shieldImg[3] = ImageIO.read(getClass().getResource("/images/shield3.png"));
	  
	  wandImg[0] = ImageIO.read(getClass().getResource("/images/wand.png"));
	  wandImg[1] = ImageIO.read(getClass().getResource("/images/wand1.png"));
	  wandImg[2] = ImageIO.read(getClass().getResource("/images/wand2.png"));
	  wandImg[3] = ImageIO.read(getClass().getResource("/images/wand3.png"));
	  
	  manaStoneImg = ImageIO.read(getClass().getResource("/images/manastone.png"));
	  
	  keyImg = ImageIO.read(getClass().getResource("/images/key.png"));
	  heroImg = ImageIO.read(getClass().getResource("/images/hero.png"));
	  
	  background = ImageIO.read(getClass().getResource("/images/background.png"));
	  queenbee = ImageIO.read(getClass().getResource("/images/Queen_Bee.png"));
	  frogwizard = ImageIO.read(getClass().getResource("/images/Frog_Wizard.png"));
	  livingshadow = ImageIO.read(getClass().getResource("/images/Living_Shadow.png"));
	  goldBagImg = ImageIO.read(getClass().getResource("/images/goldBag.png"));
	  
	  arrowImg = ImageIO.read(getClass().getResource("/images/arrow.png"));
	  
	  swordImgBleed[0] = ImageIO.read(getClass().getResource("/images/swordBleeding.png"));
	  swordImgBleed[1] = ImageIO.read(getClass().getResource("/images/swordBleeding1.png"));
	  swordImgBleed[2] = ImageIO.read(getClass().getResource("/images/swordBleeding2.png"));
	  swordImgBleed[3] = ImageIO.read(getClass().getResource("/images/swordBleeding3.png"));
	  
	  swordImgFreeze[0] = ImageIO.read(getClass().getResource("/images/swordFreeze.png"));
	  swordImgFreeze[1] = ImageIO.read(getClass().getResource("/images/swordFreeze1.png"));
	  swordImgFreeze[2] = ImageIO.read(getClass().getResource("/images/swordFreeze2.png"));
	  swordImgFreeze[3] = ImageIO.read(getClass().getResource("/images/swordFreeze3.png"));
	  
	  swordImgWeaken[0] = ImageIO.read(getClass().getResource("/images/swordWeaken.png"));
	  swordImgWeaken[1] = ImageIO.read(getClass().getResource("/images/swordWeaken1.png"));
	  swordImgWeaken[2] = ImageIO.read(getClass().getResource("/images/swordWeaken2.png"));
	  swordImgWeaken[3] = ImageIO.read(getClass().getResource("/images/swordWeaken3.png"));
	  
	  axeImgBleed[0] = ImageIO.read(getClass().getResource("/images/axeBleeding.png"));
	  axeImgBleed[1] = ImageIO.read(getClass().getResource("/images/axeBleeding1.png"));
	  axeImgBleed[2] = ImageIO.read(getClass().getResource("/images/axeBleeding2.png"));
	  axeImgBleed[3] = ImageIO.read(getClass().getResource("/images/axeBleeding3.png"));
	  
	  
	  axeImgFreeze[0] = ImageIO.read(getClass().getResource("/images/axeFreeze.png"));
	  axeImgFreeze[1] = ImageIO.read(getClass().getResource("/images/axeFreeze1.png"));
	  axeImgFreeze[2] = ImageIO.read(getClass().getResource("/images/axeFreeze2.png"));
	  axeImgFreeze[3] = ImageIO.read(getClass().getResource("/images/axeFreeze3.png"));
	  
	  
	  axeImgWeaken[0] = ImageIO.read(getClass().getResource("/images/axeWeaken.png"));
	  axeImgWeaken[1] = ImageIO.read(getClass().getResource("/images/axeWeaken1.png"));
	  axeImgWeaken[2] = ImageIO.read(getClass().getResource("/images/axeWeaken2.png"));
	  axeImgWeaken[3] = ImageIO.read(getClass().getResource("/images/axeWeaken3.png"));
	}
	
	/**
	 *  drawing the backpack
	 *  @param Graphics2D
	 *  @param Backpack bp
	 *  @param float startx
	 *  @param float starty
	 *  @int cell
	 */
	public void drawBackPack(Graphics2D graphics,Backpack bp,float startx,float starty,int cell) { 
		for (int i = 0 ; i < bp.ligne() ; i++) {
			for (int j = 0 ; j < bp.colonne() ; j++) {
	       		 
				float x = startx + j*cell;
				float y = starty + i*cell;
				if (bp.getBackTrue(i,j) == true) {
					graphics.setColor(Color.YELLOW);
					graphics.fill(new Rectangle2D.Float(x,y,cell, cell));
					graphics.setColor(Color.RED);
					graphics.draw(new Rectangle2D.Float(x,y,cell, cell));
				}
				else {
					graphics.setColor(Color.ORANGE);
					graphics.fill(new Rectangle2D.Float(x,y,cell, cell));
					graphics.setColor(Color.RED);
					graphics.draw(new Rectangle2D.Float(x,y,cell, cell));
	       		  
				}
			}
		}
		Set<Item> drawnItems = new HashSet<>();
		for (int c = 0; c < bp.ligne(); c++) {
			for (int v = 0; v < bp.colonne(); v++) {
				Item item = bp.getBackItem(c, v);
				if (item!=null && !drawnItems.contains(item)) {

					var origin = bp.getItemOrigin(item);
					float x = startx + origin.y() * cell;
					float y = starty + origin.x() * cell;
					float itemWidth = item.rotateWidth();
					float itemHeight = item.rotateHeight();
					int cellWidth = (int) Math.ceil(itemWidth / cell);
					int cellHeight = (int) Math.ceil(itemHeight / cell);      
					float zoneWidth = cellWidth * cell;
					float zoneHeight = cellHeight * cell;
					float centeredX = x + (zoneWidth - itemWidth) / 2f;
					float centeredY = y + (zoneHeight - itemHeight) / 2f;
					drawItem(graphics, item, centeredX, centeredY);				
				}
			}
		}
	}
	
	/**
	 *  drawing the item in the backpack
	 *  @param Graphics2D
	 *  @param Item item
	 *  @param float x
	 *  @param float y
	 */
	public void drawItem(Graphics2D graphics, Item item, float x, float y) {
    switch (item) {
	    case Sword sword->drawSword(graphics, sword, x, y);
	    case Bow bow->drawBow(graphics, bow, x, y);
	    case Key key->drawKey(graphics, key, x, y);
	    case Helmet helmet->drawHelmet(graphics, helmet, x, y);
	    case Shield shield->drawShield(graphics, shield, x, y);
	    case ManaStone mana->drawManaStone(graphics, mana, x, y);
	    case Wand wand->drawWand(graphics, wand, x, y);
	    case Gold gold->drawGold(graphics, gold, x, y);
	    case Arrow arrow->drawArrow(graphics, arrow, x, y);
	    case Malediction mal->drawMalediction(graphics, mal, x, y);
	    case Axe axe->drawAxe(graphics, axe, x, y);
	    default-> {} 
    }
	}
	/**
	 *  drawing the arrow in the backpack
	 *  @param Graphics2D
	 *  @param Arrow arrow
	 *  @param float x
	 *  @param float y
	 */
	public void drawArrow(Graphics2D graphics,Arrow arrow,float x ,float y) {
		Objects.requireNonNull(graphics);
		Objects.requireNonNull(arrow);
		graphics.drawImage(arrowImg, (int)x, (int)y,(int)arrow.width(),(int) arrow.height(), null);
	}
	
	/**
	 *  drawing the wand in the backpack
	 *  @param Graphics2D
	 *  @param Wand wand
	 *  @param float x
	 *  @param float y
	 */
	public void drawWand(Graphics2D graphics,Wand wand,float x ,float y) {
		Objects.requireNonNull(graphics);
		Objects.requireNonNull(wand);
		graphics.drawImage(wandImg[wand.shape().numberRotation()], (int)x, (int)y,(int)wand.rotateWidth(),(int) wand.rotateHeight(), null);
	}
	
	/**
	 *  drawing the manastone in the backpack
	 *  @param Graphics2D
	 *  @param ManaStone manastone
	 *  @param float x
	 *  @param float y
	 */
	public void drawManaStone(Graphics2D graphics,ManaStone manastone,float x ,float y) {
		Objects.requireNonNull(graphics);
		Objects.requireNonNull(manastone);
		graphics.drawImage(manaStoneImg, (int)x, (int)y,(int)manastone.rotateWidth(),(int) manastone.rotateHeight(), null);
	}
	
	/**
	 *  drawing the shield in the backpack
	 *  @param Graphics2D
	 *  @param Shield shield
	 *  @param float x
	 *  @param float y
	 */
	public void drawShield(Graphics2D graphics,Shield shield,float x ,float y) {
		Objects.requireNonNull(graphics);
		Objects.requireNonNull(shield);
		graphics.drawImage(shieldImg[shield.shape().numberRotation()], (int)x, (int)y,(int)shield.rotateWidth(),(int) shield.rotateHeight(), null);
	}

	/**
	 *  drawing the sword in the backpack
	 *  @param Graphics2D
	 *  @param Sword sword
	 *  @param float x
	 *  @param float y
	 */
	public void drawSword(Graphics2D graphics,Sword sword,float x ,float y) {
		Objects.requireNonNull(graphics);
		Objects.requireNonNull(sword);
		switch (sword.statusEffect()) {
		case  StatusEffect.NONE-> graphics.drawImage(swordImg[sword.shape().numberRotation()], (int)x, (int)y,(int)sword.rotateWidth(),(int) sword.rotateHeight(), null); 
		case  StatusEffect.BLEEDING-> graphics.drawImage(swordImgBleed[sword.shape().numberRotation()], (int)x, (int)y,(int)sword.rotateWidth(),(int) sword.rotateHeight(), null);
		case  StatusEffect.FREEZE-> graphics.drawImage(swordImgFreeze[sword.shape().numberRotation()], (int)x, (int)y,(int)sword.rotateWidth(),(int) sword.rotateHeight(), null);
		case  StatusEffect.WEAKEN-> graphics.drawImage(swordImgWeaken[sword.shape().numberRotation()], (int)x, (int)y,(int)sword.rotateWidth(),(int) sword.rotateHeight(), null);
		};
		
	}
	
	/**
	 *  drawing the axe in the backpack
	 *  @param Graphics2D
	 *  @param Axe axe
	 *  @param float x
	 *  @param float y
	 */
	public void drawAxe(Graphics2D graphics,Axe axe,float x ,float y) {
		Objects.requireNonNull(graphics);
		Objects.requireNonNull(axe);
		switch(axe.statusEffect()) {
		case StatusEffect.NONE ->graphics.drawImage(axeImg[axe.shape().numberRotation()], (int)x, (int)y,(int)axe.rotateWidth(),(int) axe.rotateHeight(), null); 
		case StatusEffect.BLEEDING ->graphics.drawImage(axeImgBleed[axe.shape().numberRotation()], (int)x, (int)y,(int)axe.rotateWidth(),(int) axe.rotateHeight(), null); 
		case StatusEffect.FREEZE ->graphics.drawImage(axeImgFreeze[axe.shape().numberRotation()], (int)x, (int)y,(int)axe.rotateWidth(),(int) axe.rotateHeight(), null); 
		case StatusEffect.WEAKEN ->graphics.drawImage(axeImgWeaken[axe.shape().numberRotation()], (int)x, (int)y,(int)axe.rotateWidth(),(int) axe.rotateHeight(), null); 
		}
		
	}
	
	/**
	 *  drawing the gold in the backpack
	 *  @param Graphics2D
	 *  @param Gold gold
	 *  @param float x
	 *  @param float y
	 */
	public void drawGold(Graphics2D graphics,Gold gold,float x,float y){
		Objects.requireNonNull(graphics);
		Objects.requireNonNull(gold);
		graphics.drawImage(goldBagImg, (int)x, (int)y,(int)gold.width(),(int)gold.height(), null); 
}

	/**
	 *  drawing the bow in the backpack
	 *  @param Graphics2D
	 *  @param Bow bow
	 *  @param float x
	 *  @param float y
	 */
	public void drawBow(Graphics2D graphics, Bow bow, float x, float y) {
		Objects.requireNonNull(graphics);
		Objects.requireNonNull(bow);
		graphics.drawImage(bowImg[bow.shape().numberRotation()], (int)x, (int)y,(int)bow.rotateWidth(),(int)bow.rotateHeight(), null);
  
	}
	
	/**
	 *  drawing the item in the backpack
	 *  @param Graphics2D
	 *  @param Helmet helmet
	 *  @param float x
	 *  @param float y
	 */
	public void drawHelmet(Graphics2D graphics, Helmet helmet, float x, float y) {
		Objects.requireNonNull(graphics);
		Objects.requireNonNull(helmet);
		graphics.drawImage(helmetImg[helmet.shape().numberRotation()], (int)x, (int)y,(int)helmet.rotateWidth(),(int)helmet.rotateHeight(), null);  
	}
	
	/**
	 *  drawing the button
	 *  @param Graphics2D
	 *  @param float x
	 *  @param float y
	 */
	public void drawReturnButton(Graphics2D graphics, float x , float y) {
		Objects.requireNonNull(graphics);
		float buttonW = 120;
		float buttonH = 50;
    graphics.setColor(Color.LIGHT_GRAY);
    graphics.fill(new Rectangle2D.Float(x, y, buttonW, buttonH));
    graphics.setColor(Color.BLACK);
    graphics.draw(new Rectangle2D.Float(x, y, buttonW, buttonH)); 
    graphics.drawString("DROP", x + 30, y + 30);
	}
	
	/**
	 *  drawing the map 
	 *  @param Graphics2D
	 *  @param float starx
	 *  @param float starty
	 *  @param Floor f
	 *  @param int cell
	 *  @param int currentRoomX
	 *  @param int currentRoomY
	 */
  public void drawMap(Graphics2D graphics,float startx,float starty,Floor f,int cell,int currentRoomX, int currentRoomY) {
  	Objects.requireNonNull(graphics);
  	Objects.requireNonNull(f);
  	for (int i = 0 ; i < f.ligne() ; i++) {
  		for (int j = 0 ; j < f.colonne() ; j++) {
  			float x = startx + j*cell;
  			float y = starty + i*cell;
              
  			Room r = f.getRoom(i,j);
  			Color couleur = switch (r) {
	  			case EntryRoom _-> Color.BLUE;
	        case ExitRoom _-> Color.RED;
	        case EnemyRoom _-> Color.BLACK;
	        case HealerRoom _-> Color.PINK;
	        case MerchantRoom _-> Color.CYAN;
	        case MysteryRoom _-> Color.DARK_GRAY;
	        case TresorRoom _ -> Color.YELLOW;
	        case EmptyRoom _-> Color.WHITE;
	        case Wall _ -> Color.gray;
	        default -> Color.ORANGE;
  			};
      
      graphics.setColor(couleur);
      graphics.fill(new Rectangle2D.Float(x,y,cell, cell));
      graphics.setColor(Color.WHITE);
      graphics.draw(new Rectangle2D.Float(x,y,cell, cell));
  		}
  	}
  graphics.setColor(Color.ORANGE);
  float heroX = startx + currentRoomY * cell;
  float heroY = starty + currentRoomX * cell;
  graphics.fill(new Rectangle2D.Float(heroX+10, heroY+10, cell-20, cell-20));
  }
  
	/**
	 *  drawing the hp
	 *  @param Graphics2D
	 *  @param float coordx
	 *  @param float coordy
	 *  @param Hero hero
	 */
  public void drawHP(Graphics2D graphics,float coordX, float coordY,Hero hero) {
		Objects.requireNonNull(graphics);
		Objects.requireNonNull(hero);
		for (int i = 0 ; i < hero.HPmax() ; i++) {
	    graphics.setColor(Color.LIGHT_GRAY);
	    graphics.fill(new Rectangle2D.Float(coordX + i*20,coordY,20, 20));
	    if (i < hero.HP()) {
	    	graphics.setColor(Color.GREEN);
	    	graphics.fill(new Rectangle2D.Float(coordX + i*20,coordY,20, 20));
	    }
	    graphics.setColor(Color.BLACK);
	    graphics.draw(new Rectangle2D.Float(coordX + i*20,coordY,20, 20));
		}
  }
  
	/**
	 *  drawing the xp
	 *  @param Graphics2D
	 *  @param float coordx
	 *  @param float coordy
	 *  @param Hero hero
	 */
  public void drawXP(Graphics2D graphics,float coordX, float coordY,Hero hero) {
  	Objects.requireNonNull(graphics);
  	Objects.requireNonNull(hero);
  	for (int i = 0 ; i < hero.XPMax() ; i++) {
  			
  		graphics.setColor(Color.LIGHT_GRAY);
  		graphics.fill(new Rectangle2D.Float(coordX + i*5,coordY,5, 5));
  		graphics.setColor(Color.BLACK);
  		graphics.draw(new Rectangle2D.Float(coordX + i*5,coordY,5, 5));
  		if (i < hero.XP()) {
  			graphics.setColor(Color.BLUE);
  			graphics.fill(new Rectangle2D.Float(coordX + i*5,coordY,5, 5));
  	    	  	
  		}
  	}
  }
  	
	/**
	 *  drawing the button of healing
	 *  @param Graphics2D
	 *  @param float x
	 *  @param float y
	 *  @param float healW
	 *  @param float healH
	 *  @param HealerRoom room
	 */
  public void drawButtonHeal(Graphics2D graphics,float x ,float y ,float healW,float healH,HealerRoom room) {
  	graphics.setColor(Color.PINK);
  	graphics.fill(new Rectangle2D.Float(x,y,healW,healH));
		graphics.setColor(Color.BLACK);
		graphics.draw(new Rectangle2D.Float(x,y,healW,healH));
		
		graphics.drawString("Heal " +room.heal(),x + healW/2,y +healH/2 );
		}
  	
	/**
	 *  drawing the chest
	 *  @param Graphics2D
	 *  @param float x
	 *  @param float y
	 *  @param float chestW
	 *  @param float chestH
	 */
  public void drawChest(Graphics2D graphics,float x ,float y,float chestW, float chestH) {
		graphics.setColor(Color.YELLOW);
		graphics.fill(new Rectangle2D.Float(x,y,chestW,chestH));
		graphics.setColor(Color.BLACK);
		graphics.draw(new Rectangle2D.Float(x,y,chestW,chestH));
		float lockW = chestW *0.15f;
		float lockH = chestH *0.25f;
		float lockX = x + (chestW - lockW) /2f;
		float lockY = y +(chestH -lockH)/2f;
		graphics.setColor(Color.BLACK);
		graphics.fill(new Rectangle2D.Float(lockX,lockY,lockW,lockH));
  }
  
	/**
	 *  drawing the chestbutton
	 *  @param Graphics2D
	 *  @param float x
	 *  @param float y
	 *  @param float buttonW
	 *  @param float buttonH
	 */
  public void drawButtonChest(Graphics2D graphics,float x ,float y ,float buttonW,float buttonH) {
		graphics.setColor(Color.GRAY);
		graphics.fill(new Rectangle2D.Float(x,y,buttonW,buttonH));
		graphics.setColor(Color.BLACK);
		graphics.draw(new Rectangle2D.Float(x,y,buttonW,buttonH));
		graphics.drawString("Ouvrir" ,x + buttonW/2 - 20,y +buttonH/2 );
  	}
  
  	
	/**
	 *  drawing the hero with his stats
	 *  @param Graphics2D
	 *  @param Hero hero
	 */
	public void drawHero(Graphics2D graphics, Hero hero) {
		graphics.drawImage(heroImg,  500, 700,250, 300, null);
		graphics.setColor(Color.WHITE);
		graphics.drawString("Energy : " + hero.energyPoint(), 400, 680);
		graphics.drawString("Gold :"+ hero.gold(), 400, 700);
		graphics.drawString("Mana :"+ hero.mana(), 400, 720);
		graphics.drawString("Protection :"+ hero.protection(), 400, 740);
	}
		
	/**
	 *  drawing the enemies
	 *  @param Graphics2D
	 *  @param List<Enemy> list of enemies
	 */
	public void drawEnemy(Graphics2D graphics,List<Enemy> enemies) {
		int decalage = 0;
		for (var enemy:enemies) {
			graphics.setColor(Color.RED);
			//graphics.fill(new Rectangle2D.Float( 1200 + decalage, 780 ,100, 200));
			switch(enemy) {
			case QueenBee q ->graphics.drawImage(queenbee,1200 + decalage, 700 ,(int) 250, (int) 300, null);
			case FrogWizard f ->graphics.drawImage(frogwizard,1200 + decalage, 700 ,(int) 250, (int) 300, null);
			case LivingShadow l ->graphics.drawImage(livingshadow,1200 + decalage, 700 ,(int) 250, (int) 300, null);
			default -> {}
			};
			
			graphics.setColor(Color.WHITE);
			graphics.drawString("HP : " + enemy.HP() +" protection : "+  enemy.protection(), 1250 + decalage , 650);
		int act = enemy.nextAction();
		if (act == 1)
			graphics.drawString("I WILL ATTACK YOU !", 1250 + decalage , 730);
		else
			graphics.drawString("I WILL PROTECT MYSELF !", 1250 + decalage , 730);
		decalage += 300;
		
		}	
	}
	
	/**
	 *  drawing the key
	 *  @param Graphics2D
	 *  @param Key key
	 *  @param float x
	 *  @param float y
	 */
	public void drawKey(Graphics2D graphics,Key key,float x ,float y) {
		graphics.drawImage(keyImg, (int)x, (int)y,(int)key.width(),(int) key.height(), null);
	}
		
	/**
	 *  drawing the background
	 *  @param Graphics2D
	 *  @param float width
	 *  @param float height
	 */
	public void drawBackground(Graphics2D graphics,float width, float height) {
		graphics.drawImage(background,0, 0,(int) width, (int)height, null);
	}
	
	/**
	 *  drawing the fighting button 
	 *  @param Graphics2D
	 *  @param float buttonEndTurnX
	 *  @param float buttonEndTurnY
	 *  @param float buttonEndTurnW
	 *  @param float buttonEndTurnH
	 */
	public void drawFight(Graphics2D graphics, float  buttonEndTurnX, float  buttonEndTurnY, float  buttonEndTurnW, float  buttonEndTurnH) {
		graphics.setColor(Color.WHITE);
		graphics.draw(new Rectangle2D.Float(buttonEndTurnX,buttonEndTurnY,buttonEndTurnW,buttonEndTurnH));
		graphics.drawString("END TURN", 655, 560);
	}

	/**
	 *  drawing the fighting button 
	 *  @param Graphics2D
	 *  @param float x
	 *  @param float y
	 *  @param float buttonW
	 *  @param float buttonH
	 *  @param Item item
	 */
	public void drawButtonItem(Graphics2D graphics,float x,float y ,float buttonW, float buttonH ,Item item) {
		graphics.setColor(Color.GRAY);
		graphics.fill(new Rectangle2D.Float(x,y,buttonW,buttonH));
		graphics.setColor(Color.BLACK);
		graphics.draw(new Rectangle2D.Float(x,y,buttonW,buttonH));
		graphics.drawString("BUY " + item.name(), x + 5, y + buttonH / 2);
		graphics.drawString("FOR " + item.price(), x + 5, y + buttonH / 2 + 14);

	}
	
	
	/**
	 *  drawing the fighting button 
	 *  @param Graphics2D
	 *  @param MerchantROom merchantRoom
	 *  @param float startX
	 *  @param float starty
	 *  @param float buttonW
	 *  @param float buttonH
	 */
	public void drawButtonMerchantMerchandise(Graphics2D graphics,MerchantRoom merchantRoom ,float startX,float startY,float buttonW, float buttonH) {
		int space = 0;
		for (var item:merchantRoom.merchandise()) {
			drawButtonItem(graphics,startX + + space,startY,buttonW,buttonH,item);
			space+=buttonW + 40;
		}
	}
	
	/**
	 *  drawing the shape
	 *  @param Graphics2D
	 *  @param Shape shape
	 *  @param float baseX
	 *  @param float baseY
	 */
	public void drawShape(Graphics2D graphics, Shape shape, float baseX, float baseY) {
    int cell = 100;

    for (var p : shape.points()) {
        float x = baseX + p.y() * cell;
        float y = baseY + p.x() * cell;

        Rectangle2D rect = new Rectangle2D.Float(x, y, cell, cell);

        graphics.setColor(Color.BLACK);
        graphics.fill(rect);

        graphics.setColor(Color.RED);
        graphics.draw(rect);
    }
	}
	
	/**
	 *  drawing the shape
	 *  @param Graphics2D
	 *  @param Malediction malediction
	 *  @param float startX
	 *  @param float startY
	 */
	public void drawMalediction(Graphics2D graphics,Malediction malediction,float startX,float startY) {
		drawShape(graphics,malediction.shape(),startX,startY);
	}
	
	/**
	 *  drawing the shape
	 *  @param Graphics2D
	 *  @param float x
	 *  @param float y
	 *  @param float w
	 *  @param float h
	 *  @param int k
	 */
	public void drawMaledictionRefuseButton(Graphics2D graphics,float x,float y ,float w,float h,int k) {
		graphics.setColor(Color.DARK_GRAY);
		graphics.fillRect((int) x, (int) y, (int) w, (int) h);

		graphics.setColor(Color.BLACK);
		graphics.drawRect((int) x, (int) y, (int) w, (int) h);

		graphics.drawString("REFUSE MALEDICTION FOR  " + k + " HP)", x ,y + h / 2 );
	}
	
	/**
	 *  drawing the remove button of the malediction
	 *  @param Graphics2D
	 *  @param float x
	 *  @param float y
	 *  @param float w
	 *  @param float h
	 */
	public void drawMaledictionRemoveButton(Graphics2D graphics,float x,float y ,float w,float h) {
		graphics.setColor(Color.DARK_GRAY);
		graphics.fillRect((int) x, (int) y, (int) w, (int) h);

		graphics.setColor(Color.BLACK);
		graphics.drawRect((int) x, (int) y, (int) w, (int) h);

		graphics.drawString("REMOVE MALEDICTION FOR NEGATIF EFFECT  ", x ,y + h / 2 );
	}
	
	/**
	 *  drawing the score
	 *  @param Graphics2D
	 *  @param int score
	 */
	public void drawScore(Graphics2D graphics,int score) {
		graphics.setColor(Color.WHITE);
		graphics.drawString("Score : " + score,50,50);
	}
	
	/**
	 *  drawing the shape
	 *  @param Graphics2D
	 *  @param int width
	 *  @param int height
	 *  @param int score
	 *  @param List<Integer> hallofFame
	 */
	public void drawEnd(Graphics2D graphics,int width,int height,int score,List<Integer> hallOfFame) {
		graphics.setColor(Color.BLACK);
		graphics.fill(new Rectangle2D.Float(0,0,width,height));
		graphics.setColor(Color.WHITE);
		graphics.drawString("Score de votre partie : " + score,width/2,height/2);
		graphics.drawString("Hall of fame",width/2,height/2+20);
		int espace = 50;
		for (var s:hallOfFame) {
			graphics.drawString("Score : " + s,width/2,height/2 + espace);
			espace += 20;
		}
		
	}
}



