package fr.uge.main;

import java.awt.Color;
import java.io.IOException;

import com.github.forax.zen.Application;
import com.github.forax.zen.KeyboardEvent;
import com.github.forax.zen.PointerEvent;

import fr.uge.backpack.Backpack;
import fr.uge.floor.Floor;
import fr.uge.game.SimpleGameController;
import fr.uge.game.SimpleGameData;
import fr.uge.game.SimpleGameView;
import fr.uge.game.ViewConfig;
import fr.uge.graphique.Graphique;
import fr.uge.personnage.Hero;

/**
 *  class for the main 
 */
public class Main {
	public static void main(String[] args) {
		Application.run(Color.BLACK, context -> {
			var screenInfo = context.getScreenInfo();
			var width = screenInfo.width();
			var height = screenInfo.height();
			Backpack bp = new Backpack(5,7);
			bp.initializeBp();
			Hero hero = new Hero("Asterion", 20,20,bp,0);
			Floor f = new Floor(hero,2,0);
			f.initializeFloor1();
			SimpleGameData model = new SimpleGameData(hero,f);
			ViewConfig config = ViewConfig.createDefault(width, height, f.ligne(), f.colonne(), bp.ligne(), bp.colonne());
			SimpleGameController controller = new SimpleGameController(model,config);
			Graphique g;
	    try {
	    	g = new Graphique();
	    } catch (IOException e) {
	    	System.err.println(e.getMessage());
	    	System.exit(1);
	    	return;
	    }
	    SimpleGameView view = new SimpleGameView(model,config,g);
	    while(true) {
	    	var event = context.pollOrWaitEvent(10);
	    	
	  		if ((model.hero().HP() <= 0 || model.currentFloor() == 4) && model.hallOfFame().isEmpty()) {
	  			model.handleEndGame(model.hero());
	  			
	  		}
	    	if (event instanceof PointerEvent p && p.action() == PointerEvent.Action.POINTER_DOWN) {
	    		controller.handleClick(p.location().x(),p.location().y());
	    	}
	    	if (event instanceof KeyboardEvent k && k.action() == KeyboardEvent.Action.KEY_PRESSED) {
	    		
	    		if (k.key() == KeyboardEvent.Key.ESCAPE) {
	    			context.dispose();
	    			return;
	    		}
	    		if (k.key() == KeyboardEvent.Key.R)
	    			controller.handleKey("R");
	    	}
	    	context.renderFrame(graphics-> {
	    		view.draw(graphics, width, height);
	    	});
	    }
		});
	}
}