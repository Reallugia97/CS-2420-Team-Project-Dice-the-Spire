package application;

import java.util.LinkedHashSet;
import java.util.Set;

import entity.Player;
import event.MysteryEvent;
import javafx.application.Platform;
import javafx.stage.Stage;
import map.MapGenerator;
import ui.MapView;

public class GameController {
	
    private MapGenerator mapGenerator;
    private int currentNode = -1;
    private final Set<Integer> visited = new LinkedHashSet<>();
    private Player player;
    private MysteryEvent mysteryEvent;
	private final SceneManager sceneManager;
	
	public GameController(Stage stage) {
		this.sceneManager = new SceneManager(stage, this);
	}
	
	 /**
     * Initiates a new game, generating a new map and calling showMap().
     */
    public void startNewGame() {
    	player = new Player();
    	sceneManager.bindHud(player);
    	player.setOnDeath(() -> Platform.runLater(this::showGameOver));
    	mysteryEvent = new MysteryEvent();
    	mapGenerator = new MapGenerator();
    	mapGenerator.generate();
    	currentNode = -1;
    	visited.clear();
    	showMap();
    }
	
    /**
     * Displays the main menu screen
     */
	public void showMainMenu() {
		sceneManager.switchTo("MainMenu");
	}
	
	/**
	 * Displays the current map.
	 */
	public void showMap() {
		sceneManager.setRoot(new MapView(mapGenerator, currentNode, visited, this::onNodeSelected, this::showMainMenu));
	}
	
	/**
     * Displays the settings screen
     */
	public void showSettings() {
		sceneManager.switchTo("Settings");
	}
	
	private void showGameOver() {
		sceneManager.switchToAfterDelay("GameOver", 1.5);
	}
	
	/**
	 * Handles what should happen when a node is selected and refreshes the map to
	 * display the new position.
	 * 
	 * @param vertex The new node selected
	 */
	private void onNodeSelected(int vertex) {
		currentNode = vertex;
		visited.add(vertex);
		
		switch (mapGenerator.getType(vertex)) {
			case SHOP -> sceneManager.switchTo("Shop");
			case MYSTERY -> sceneManager.switchTo("MysteryEvent");
			case REST -> sceneManager.switchTo("Rest");
			default -> showMap();
		}
	}
	
    public Player getPlayer() {
    	return player;
    }
    
    public MysteryEvent getMysteryEvent() {
    	return mysteryEvent;
    }
    
    public int getCurrentFloor() {
    	if (currentNode < 0) {
    		return 1;
    	}
    	return mapGenerator.levelOf(currentNode) + 1;
    }
}
