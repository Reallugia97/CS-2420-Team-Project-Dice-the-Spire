package ui;

import application.GameController;
import application.SceneManager;
import javafx.application.Platform;
import javafx.fxml.FXML;

/**
 * Handles the button actions of the main menu.
 * 
 * @author Sterling + Brayden
 */
public class MainMenu implements GameAware{
	
	private GameController game;
	
	/**
	 * Starts new game
	 */
	@FXML
	private void openMap() {
		game.startNewGame();
	}
	
	/**
	 * Opens the settings
	 */
	@FXML
	private void openSettings() {
		game.showSettings();
	}
	
	/**
	 * Exits the game
	 */
	@FXML
	private void quitGame() {
		Platform.exit();
	}

	@Override
	public void setGame(GameController game) {
		this.game = game;
	}
}
