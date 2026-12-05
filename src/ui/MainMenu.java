package ui;

import application.GameController;
import javafx.application.Platform;
import javafx.fxml.FXML;

/**
 * Handles the button actions of the main menu.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Sterling + Brayden
 */
public class MainMenu implements GameAware{
	
	private GameController game;
	

	@FXML
	private void openMap() {
		game.startNewGame();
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
