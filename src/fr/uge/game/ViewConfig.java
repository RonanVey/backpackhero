package fr.uge.game;

/**
 * record to save every variable and coord for the graphic part
 */
public record ViewConfig(
	float width,
  float height,
  int cellSize,
  int cellMapSize,
  float startXBackpack,
  float startYBackpack,
  float startXFloor,
  float startYFloor,
  float buttonX,
  float buttonY,
  float buttonW,
  float buttonH,
  float healX,
  float healY,
  float healW,
  float healH,
  float chestX,
  float chestY,
  float chestW,
  float chestH,
  float buttonChestX,
  float buttonChestY,
  float buttonEndTurnX,
  float buttonEndTurnY,
  float buttonEndTurnW,
  float buttonEndTurnH,
  float merchantButtonX,
  float merchantButtonY,
  float buttonMerchantW,
  
  float buttonMerchantH,
  float maledictionX,
  float maledictionY,
  float maledictionButtonX,
  float maledictionButtonY,
  float maledictionButtonW,
  float maledictionButtonH,
  float removeMaledictionButtonX,
  float removeMaledictionButtonY,
  float removeMaledictionButtonW,
  float removeMaledictionButtonH) 
	
{

	public static ViewConfig createDefault(float screenWidth, float screenHeight,int floorLigne, int floorColonne,int backpackLigne, int backpackColonne) {
		int cell = 100;
		int cellMap = 50;
		
		float startXBackPack = (screenWidth - backpackColonne * cell)/2f;
		float startYBackPack = 0;
		
    float startXFloor = screenWidth - (floorColonne * cellMap);
    float startYFloor = 0;
	
		float buttonW = 120;
    float buttonH = 50;
    float buttonX = screenWidth - buttonW - 20;
    float buttonY = startYFloor + floorLigne *cellMap + 20 ;
    
    float healX = screenWidth-250;
    float healY = screenHeight-400;
    float healW = 150;
    float healH = 50;
    
    float chestW = 100;
    float chestH = 80;
    float chestX = screenWidth - 300;
    float chestY = screenHeight - 200;
    float buttonChestX =screenWidth - 300;
    float buttonChestY = screenHeight - 300;
    
    float buttonEndTurnW = 70;
    float buttonEndTurnH = 30;
    float buttonEndTurnX = 650;
    float buttonEndTurnY = screenHeight/2;
    
    float merchantButtonX = screenWidth/2 - (backpackColonne*cell)/2;
    float merchantButtonY = backpackLigne*cell + 30;
    float buttonMerchantW = buttonW + 30;
    float buttonMerchantH = buttonH;
    float maledictionX = startXFloor;
    float maledictionY = startYFloor +floorLigne * cellMap +20;
    float maledictionButtonW = 250;
    float maledictionButtonH = 100;
    float maledictionButtonX = maledictionX;
    float maledictionButtonY = maledictionY + 500;
    float removeMaledictionButtonW = 250;
    float removeMaledictionButtonH = 100;
    float removeMaledictionButtonX = startXBackPack- 300;
    float removeMaledictionButtonY = startYBackPack + backpackLigne * cell +20;
    
    
    
    return new ViewConfig(
    		screenWidth,screenHeight,cell,cellMap, startXBackPack,startYBackPack,
    		startXFloor,startYFloor,buttonX,buttonY,buttonW,buttonH,healX,healY,healW,healH,
    		chestX,chestY,chestW,chestH,buttonChestX,buttonChestY,buttonEndTurnX,
    		buttonEndTurnY,buttonEndTurnW,buttonEndTurnH,merchantButtonX,
    		merchantButtonY,buttonMerchantW,buttonMerchantH,maledictionX,maledictionY,maledictionButtonX,maledictionButtonY,maledictionButtonW,maledictionButtonH,
    		removeMaledictionButtonX,removeMaledictionButtonY,removeMaledictionButtonW,removeMaledictionButtonH);
	}
	public static boolean isClickInArea(float clickX, float clickY, float areaX,float areaY, float areaW, float areaH) {
		if (clickX >= areaX && clickX <= areaX + areaW  && clickY >= areaY && clickY <= areaY + areaH)
			return true;
		return false;
	}
}
