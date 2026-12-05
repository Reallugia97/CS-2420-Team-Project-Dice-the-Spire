package application;

import java.io.IOException;
import java.util.Set;

import entity.Player;
import javafx.animation.PauseTransition;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Background;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Paint;
import javafx.scene.paint.RadialGradient;
import javafx.stage.Stage;
import javafx.util.Duration;
import ui.GameAware;
import ui.HudView;
/**
 * Handles scene swapping during the game.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Sterling + Brayden
 */
public class SceneManager {
	private static final double DESIGN_W = 1920;
    private static final double DESIGN_H = 1080;
    private static final Color DEFAULT_BAR = Color.web("#1f2226");
    
    private final Stage stage;
    private final GameController game;
    private final Group scaler = new Group();
    private static final Set<String> NO_HUD = Set.of("MainMenu", "GameOver", "Victory");
    
    private final StackPane designPane = new StackPane();
    private final StackPane letterbox = new StackPane(scaler);
    private final HudView hud = new HudView();
	
    /**
     * Sets the styling and makes sure the UI is scaled to
     * the window size
     * @param stage
     */
    public SceneManager(Stage stage, GameController game) {
        this.stage = stage;
        this.game = game;

        letterbox.setStyle("-fx-background-color: #1f2226;");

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
        StackPane.setAlignment(hud, Pos.TOP_LEFT);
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
			var url = getClass().getResource("/fxml/" + fxmlName + ".fxml");
			if (url == null) {
				throw new IllegalStateException("Missing FXML: /fxml/" + fxmlName + ".fxml");
			}
			FXMLLoader loader = new FXMLLoader(url);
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
		pause.setOnFinished(_ -> switchTo(fxmlName));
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
        letterbox.setStyle("-fx-background-color: " + hex(edgeColorOf(root)) + ";");
        stage.show();
    }
    
    private Color edgeColorOf(Parent root) {
    	if (!(root instanceof Region region)) {
    		return DEFAULT_BAR;
    	}
    	region.applyCss();
    	Background bg = region.getBackground();
    	if (bg == null || bg.getFills().isEmpty()) {
    		return DEFAULT_BAR;
    	}
    	
    	Paint paint = bg.getFills().get(bg.getFills().size() - 1).getFill();
    	if (paint instanceof Color c) return c;
    	if (paint instanceof RadialGradient g) return g.getStops().getLast().getColor();
    	if (paint instanceof LinearGradient g) return g.getStops().getLast().getColor();
    	return DEFAULT_BAR;
    }

    private static String hex(Color c) {
    	return String.format("#%02X%02X%02X",
    			Math.round(c.getRed() * 255), Math.round(c.getGreen() * 255), Math.round(c.getBlue() * 255));
    }
}
