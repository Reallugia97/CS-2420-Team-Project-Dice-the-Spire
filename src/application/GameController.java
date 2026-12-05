package application;

import java.util.LinkedHashSet;
import java.util.Set;

import entity.Battle;
import entity.Enemies;
import entity.Enemy;
import entity.EnemyType;
import entity.Player;
import event.MysteryEvent;
import javafx.application.Platform;
import javafx.stage.Stage;
import map.MapGenerator;
import ui.MapView;

/**
 * Manages the overall progression of the game.
 * Creates the player and map, tracks the player's
 * location, and determines which screen or event
 * should be displayed when a node is selected.
 * 
 * @author sterling + Brayden
 */
public class GameController {
	
    private MapGenerator mapGenerator;
    private int currentNode = -1;
    private final Set<Integer> visited = new LinkedHashSet<>();
    private Player player;
    private MysteryEvent mysteryEvent;
	private final SceneManager sceneManager;
	private Battle currentBattle;
	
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
	
	/**
	 * Displays the GameOver Screen
	 */
	private void showGameOver() {
		sceneManager.switchToAfterDelay("GameOver", 2.5);
	}
	
	/**
	 * Creates enemy and displays the Battle screen
	 * @param tier
	 */
    private void startBattle(EnemyType tier) {
    	Enemy enemy = Enemies.create(tier, mapGenerator.levelOf(currentNode));
    	currentBattle = new Battle(player, enemy);
    	sceneManager.switchTo("Battle");
    }
    
    /**
     * Called when the player clicks continue after winning a battle
     */
    public void finishBattle() {
    	if (currentBattle.getEnemy().getTier() == EnemyType.BOSS) {
    		showMainMenu(); // TODO Victory screen (Maybe in the future more boss floors)
    	} else {
    		showMap();
    	}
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
			case MINION, ELITE, BOSS -> startBattle(EnemyType.valueOf(mapGenerator.getType(vertex).name()));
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

	public Battle getBattle() {
		return currentBattle;
	}
}
