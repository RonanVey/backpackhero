package fr.uge.game;

import java.util.Objects;

import fr.uge.floor.EnemyRoom;
import fr.uge.floor.ExitRoom;
import fr.uge.floor.HealerRoom;
import fr.uge.floor.MerchantRoom;
import fr.uge.floor.Room;
import fr.uge.floor.TresorRoom;
import fr.uge.item.Armor;
import fr.uge.item.Item;
import fr.uge.item.MagicObject;
import fr.uge.item.ManaStone;
import fr.uge.personnage.Enemy;

/**
 * class for the interaction between the player and the game (coord, click etc)
 */
public class SimpleGameController {
	private final SimpleGameData model;
	private final ViewConfig config;
	
	public SimpleGameController(SimpleGameData model, ViewConfig config) {
		Objects.requireNonNull(model);
		Objects.requireNonNull(config);
		this.model = model;
		this.config = config;
		
	}
	/** 
	 * handle the click of the player when he is in certain room or to interact with the malediction
	 * @param float clickX
	 * @param float clickY
	 */
	public void handleClick(float clickX, float clickY) {
		int colonneBp = (int) ((clickX - config.startXBackpack()) / config.cellSize());
		int ligneBp = (int) ((clickY - config.startYBackpack()) / config.cellSize());
		int colonneMap = (int) ((clickX - config.startXFloor()) / config.cellMapSize());
		int ligneMap = (int) ((clickY - config.startYFloor()) / config.cellMapSize());
		Room currentRoom = model.currentRoom();
		
		if (model.canRemoveMalediction()) {
			if (ViewConfig.isClickInArea(clickX,clickY,config.removeMaledictionButtonX(),config.removeMaledictionButtonY(),config.removeMaledictionButtonW(),config.removeMaledictionButtonH())) {
				model.removeMalediction();
				return;
			}
		}
		if (model.inMalediction()) {
			if (ViewConfig.isClickInArea(clickX,clickY,config.maledictionButtonX(),config.maledictionButtonY(),config.maledictionButtonW(),config.maledictionButtonH())) {
				model.refuseMalediction();
				return;
			}
			handleMaledictionClick(ligneBp,colonneBp);
			return;
		}
		if (model.inExtension()) {
			handleExtensionClick(ligneBp,colonneBp);
			return;
		}
		
		if (model.inCombat()) {
			handleFightClick(clickX, clickY, ligneBp,colonneBp);
			return;
		}
		
		if (currentRoom instanceof HealerRoom healerRoom) 
      handleHealerRoomClick(clickX, clickY, healerRoom);
		
		if (currentRoom instanceof TresorRoom tresorRoom) 
      handleTresorRoomClick(clickX, clickY, tresorRoom);
		 
		if (currentRoom instanceof MerchantRoom merchantRoom)
      handleMerchantRoomClick(clickX, clickY, merchantRoom);
		 
		handleGeneralClick(clickX,clickY,ligneBp,colonneBp,ligneMap,colonneMap);
	}
	
	private void handleExtensionClick(int l, int c) {
		model.extensionBackpack(l, c);
	}
	private void handleMaledictionClick(int l,int c ) {
    if (!model.backpack().inLimit(l, c)) {
      return;
  }
		model.placeMalediction(l,c);
			
	}
	
	private void handleFightClick(float clickX, float clickY, int ligneBp, int colonneBp) {
		Fight fight = model.currentFight();
		if (fight == null)
			return;
		if (isInBackpack(ligneBp,colonneBp)) {
			Item select = model.backpack().getBackItem(ligneBp,colonneBp);
			if (select != null)
				model.setSelectedItemInBackpack(select);
		}
		
		if (ViewConfig.isClickInArea(clickX,clickY,config.buttonEndTurnX(),config.buttonEndTurnY(),config.buttonEndTurnW(),config.buttonEndTurnH())) {
			model.endTurn();
		}
		Item selected = model.selectedItemInBackpack();
		if (selected == null)
			return;
		
		if (selected instanceof ManaStone stone) {
			model.useManaStone(stone);
			return;
		}
		
		if (selected instanceof Armor armor) {
			model.useArmor(armor);
			return;
		}
		if (model.currentRoom() instanceof EnemyRoom enemyRoom) {
			Enemy selectedEnemy = enemyRoom.enemyAt(clickX, clickY);
			if (selectedEnemy != null) {
				if (selected instanceof MagicObject magic) 
					model.useMagicObject(magic,selectedEnemy);
				else
					model.attackEnemy(selected, selectedEnemy);
			}
		}
	}
	
	private void handleHealerRoomClick(float clickX, float clickY, HealerRoom healerRoom) {
		if (ViewConfig.isClickInArea(clickX,clickY,config.healX(),config.healY(),config.healW(),config.healH()))
			model.healHero();
	}
	
	private void handleTresorRoomClick(float clickX, float clickY, TresorRoom tresorRoom) {
		if (ViewConfig.isClickInArea(clickX,clickY,config.buttonChestX(),config.buttonChestY(),config.buttonW(),config.buttonH()))
			model.openChest();
	}
	
	private void handleMerchantRoomClick(float clickX, float clickY, MerchantRoom merchantRoom) {
		float bx = config.merchantButtonX();
		float by = config.merchantButtonY();
		float bw = config.buttonMerchantW();
		float bh = config.buttonMerchantH();
		float space = 0;
		for (var item:merchantRoom.merchandise()) {
			float bx1 = bx + space;
			float by2 = by;
			if (ViewConfig.isClickInArea(clickX, clickY, bx1, by, bw, bh)) {
				model.buyItem(item);
				break;
			}
			space += bw + 40;
		}
	}
	
	private void handleGeneralClick(float clickX, float clickY, int ligneBp, int colonneBp, int ligneMap, int colonneMap) {

		Item itemInRoom = model.currentRoom().itemAt(clickX, clickY);//selec l'item de la room
		if (itemInRoom != null)
			model.setSelectedItem(itemInRoom);
		
		if (isInBackpack(ligneBp,colonneBp)) { //selec inventaire
			Item item = model.backpack().getBackItem(ligneBp, colonneBp);
			if (item != null)
				model.setSelectedItemInBackpack(item);
		}
		if (isInBackpack(ligneBp,colonneBp) && model.selectedItem() != null) { // cas ou on prend un item qui etait au sol
			if (model.placeItemInBackpack(model.selectedItem(),ligneBp,colonneBp)) {
				model.setSelectedItem(null);
			}
		}
		
		if (ViewConfig.isClickInArea(clickX, clickY, config.buttonX(), config.buttonY(), config.buttonW(), config.buttonH())) { // cas ou on drop au sol
			model.dropItemFromBackpack(model.selectedItemInBackpack());
			model.setSelectedItemInBackpack(null);
		}
		if (ViewConfig.isClickInArea(clickX, clickY, config.startXFloor(), config.startYFloor(), model.floor().colonne()*config.cellMapSize(), model.floor().ligne()*config.cellMapSize())) {
			boolean hasMoved = model.moveHero(ligneMap, colonneMap);
			if (hasMoved && model.currentRoom() instanceof ExitRoom)
				model.nextFloor();
		}
	}
	/** 
	 * handle the key r for rotation
	 * @param String key
	 */
	public void handleKey(String key) {
		if ("R".equals(key))
			model.rotationItem();
	}

	private boolean isInBackpack(int l, int c) {
		if ( l >= 0 && l < model.backpack().ligne() && c >= 0 && c < model.backpack().colonne())
			return true;
		return false;
	}
	
}
