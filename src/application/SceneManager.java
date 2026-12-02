package application;

import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;

import entity.Player;
import event.MysteryEvent;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;
import map.MapGenerator;
import ui.MapView;
import ui.GameAware;
import ui.HudView;
/**
 * Handles scene swapping during the game.
 * 
 * @author Sterling + Brayden
 */
public class SceneManager {
	private static final double DESIGN_W = 1920;
    private static final double DESIGN_H = 1080;
    
    private final Stage stage;
    private final GameController game;
    private final Group scaler = new Group();
    private static final Set<String> NO_HUD = Set.of("MainMenu", "Settings", "GameOver");
    
    private final StackPane designPane = new StackPane();
    private final HudView hud = new HudView();
	
    /**
     * TODO
     * @param stage
     */
    public SceneManager(Stage stage, GameController game) {
        this.stage = stage;
        this.game = game;

        StackPane letterbox = new StackPane(scaler);

        Scene scene = new Scene(letterbox, 1280, 720);
        scene.setFill(Color.web("#1f2226"));

        // Scale the screen to fit the window, keeping the aspect ratio
        scaler.scaleXProperty().bind(Bindings.min(
            scene.widthProperty().divide(DESIGN_W),
            scene.heightProperty().divide(DESIGN_H)));
        scaler.scaleYProperty().bind(scaler.scaleXProperty());
        
        designPane.setMinSize(DESIGN_W, DESIGN_H);
        designPane.setPrefSize(DESIGN_W, DESIGN_H);
        designPane.setMaxSize(DESIGN_W, DESIGN_H);
        StackPane.setAlignment(hud, Pos.TOP_RIGHT);
        StackPane.setMargin(hud, new Insets(20));
        scaler.getChildren().add(designPane);

        stage.setScene(scene);
        stage.centerOnScreen();
    }
    
    public void bindHud(Player player) {
    	hud.bind(player);
    }
	
	/**
	 * Builds a new scene based on the given fxml file
	 */
	public void switchTo(String fxmlName) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/" + fxmlName + ".fxml"));
			Parent root = loader.load();
			
			Object controller = loader.getController();
			if (controller instanceof GameAware aware) {
				aware.setGame(game);
			}
			
			setRoot(root, !NO_HUD.contains(fxmlName));
		} catch(IOException e) {
			throw new RuntimeException("Could not load " + fxmlName + ".fxml", e);
		}
	}
	
	public void switchToAfterDelay(String fxmlName, double seconds) {
		scaler.setDisable(true); // player cant click on the old screen
		PauseTransition pause = new PauseTransition(Duration.seconds(seconds)); // wait so the player can see the thing that killed them.
		pause.setOnFinished(e -> switchTo(fxmlName));
		pause.play();
	}
	
	public void setRoot(Parent root) {
		setRoot(root, true);
	}
	
	/**
	 * Displays the new scene
	 */
    public void setRoot(Parent root, boolean showHud) {
    	scaler.setDisable(false); // allow the player to click on the screen
        if (root instanceof Region region) {
            region.setMinSize(DESIGN_W, DESIGN_H);
            region.setPrefSize(DESIGN_W, DESIGN_H);
            region.setMaxSize(DESIGN_W, DESIGN_H);
        }
        hud.setVisible(showHud);
        hud.setManaged(showHud);
        designPane.getChildren().setAll(root, hud);
        stage.show();
    }
}
