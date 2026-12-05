package ui;

import application.GameController;
import javafx.application.Platform;
import javafx.fxml.FXML;

/**
 * Handles the button actions of the main menu.
 * 
 * @author Sterling + Brayden
 */
public class MainMenu implements GameAware{
	
	private GameController game;
	

	@FXML
	private void openMap() {
		game.startNewGame();
	}

	@FXML
	private void openSettings() {
		game.showSettings();
	}
	

	@FXML
	private void quitGame() {
		Platform.exit();
	}

	@Override
	public void setGame(GameController game) {
		this.game = game;
	}
}
