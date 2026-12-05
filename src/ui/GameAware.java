package ui;

import application.GameController;

/**
 * Implemented by FXML controllers that need to switch screens. Allows the gameController
 *  to be passed in.
 * 
 * @author Sterling + Brayden
 */
public interface GameAware {
	void setGame(GameController game);
}
