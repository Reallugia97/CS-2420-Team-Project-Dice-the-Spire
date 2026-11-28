package ui;

import application.SceneManager;
import javafx.application.Platform;
import javafx.fxml.FXML;

/**
 * Handles the logic of the main menu buttons
 * 
 * @author Sterling + Brayden
 */
public class MainMenu implements SceneAware{
	
	private SceneManager sceneManager;
	
	@FXML
	private void openMap() {
		sceneManager.startNewGame();
	}
	
	@FXML
	private void openSettings() {
		sceneManager.showSettings();
	}
	
	@FXML
	private void quitGame() {
		Platform.exit();
	}

	@Override
	public void setSceneManager(SceneManager sceneManager) {
		this.sceneManager = sceneManager;
	}
}
