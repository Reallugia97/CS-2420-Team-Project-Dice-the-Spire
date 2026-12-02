package ui;

import application.GameController;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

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
