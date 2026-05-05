package fr.uge.game;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Objects;

import fr.uge.floor.EnemyRoom;
import fr.uge.floor.HealerRoom;
import fr.uge.floor.MerchantRoom;
import fr.uge.floor.TresorRoom;
import fr.uge.graphique.Graphique;


/** 
 * class to apply the drawing method in graphique
 */
public class SimpleGameView {
	private final SimpleGameData model;
	private final ViewConfig config;
	private final Graphique g;
	
	public SimpleGameView(SimpleGameData model, ViewConfig config, Graphique g) {
		Objects.requireNonNull(model);
		Objects.requireNonNull(config);
		Objects.requireNonNull(g);
		this.model = model;
		this.config = config;
		this.g = g;
	}
	/** 
	 * calling every method of drawing
	 * @param Graphics2D graphics
	 * @param float width
	 * @param float height
	 */
	public void draw(Graphics2D graphics, float width, float height) {
		if (model.hero().HP() <= 0 || model.currentFloor() == 4) { //On dessine l'interface de fin du jeu
			g.drawEnd(graphics,(int) width, (int) height,model.score(),model.hallOfFame());
		}
		else {
			g.drawBackground(graphics, width, height);
			g.drawMap(graphics, config.startXFloor(), config.startYFloor(), model.floor(), config.cellMapSize(), model.roomX(), model.roomY());
			g.drawScore(graphics,model.score());
			g.drawBackPack(graphics,model.backpack(),config.startXBackpack(),config.startYBackpack(),config.cellSize());
			g.drawHP(graphics, 0, height -40, model.hero());
			g.drawXP(graphics, 0, height - 60, model.hero());
			g.drawHero(graphics, model.hero());
			g.drawReturnButton(graphics, config.buttonX(), config.buttonY());
			int space = 0;
			for (var item: model.currentRoom().items()) {
				g.drawItem(graphics, item, 50, 50 + space);
				space += item.height() + 30;
			}
			
			switch (model.currentRoom()) {
				case HealerRoom healerRoom -> {
					if (healerRoom.canHeal())
						g.drawButtonHeal(graphics, config.healX(), config.healY(),  config.healW(), config.healH(), healerRoom);
				}
				case TresorRoom tresorRoom -> {
					if (!tresorRoom.isOpen()) {
						g.drawChest(graphics, config.chestX(), config.chestY(), config.chestW(), config.chestH());
						g.drawButtonChest(graphics, config.buttonChestX(), config.buttonChestY(), config.buttonW(), config.buttonH());
					}
				}
				case EnemyRoom enemyRoom -> {
					g.drawFight(graphics, config.buttonEndTurnX(), config.buttonEndTurnY(), config.buttonEndTurnW(), config.buttonEndTurnH());
					g.drawEnemy(graphics, enemyRoom.enemies());
				}
				case MerchantRoom merchantRoom -> {
					g.drawButtonMerchantMerchandise(graphics, merchantRoom, config.merchantButtonX(), config.merchantButtonY(), config.buttonMerchantW(), config.buttonMerchantH());
				}
				default ->{}
			}
			if (model.inExtension()) {
				graphics.setColor(Color.WHITE);
				graphics.drawString(" YOU HAVE LVL UP YOU NEED TO CHOOSE 3 EXTENSION POINTS TO CONTINUE PLAYING ", width/2, height/2);
			}
			
			if (model.inMalediction()) {
				int k = model.kRefuseMalediction() +1 ;
				g.drawMaledictionRefuseButton(graphics,config.maledictionButtonX(),config.maledictionButtonY() ,config.maledictionButtonW() ,config.maledictionButtonH(),k);
				graphics.setColor(Color.RED);
				graphics.drawString(
				    "Une malediction ne peux pas etre au dessus d'une autre",
				    config.maledictionX(),
				    config.maledictionY() - 30
				);
				var malediction = model.maledictionP();
				float x = config.maledictionX();
				float y = config.maledictionY() ;
				g.drawItem(graphics, malediction, x, y);
				graphics.setColor(Color.RED);
				graphics.drawString("PLACE CURSE IN YOUR BACKPACK", x, y-10);
			}
			if (model.canRemoveMalediction()) {
				g.drawMaledictionRemoveButton(graphics,config.removeMaledictionButtonX(),config.removeMaledictionButtonY(),config.removeMaledictionButtonW(),config.removeMaledictionButtonH());
			}
		}
	}
}
