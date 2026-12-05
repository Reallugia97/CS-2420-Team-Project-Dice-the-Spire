package ui;

import application.GameController;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
/**
 * 	Displays the game-over screen when the player dies and allows them to return to the main menu.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author sterling + Brayden
 */
public class GameOver implements GameAware {
	
	private GameController game;
	@FXML private Label floorLabel;
	
	@Override
	public void setGame(GameController game) {
		this.game = game;
		floorLabel.setText("You died on floor " + game.getCurrentFloor());
	}
	
	@FXML
	private void returnToMenu() {
		game.showMainMenu();
	}
}
