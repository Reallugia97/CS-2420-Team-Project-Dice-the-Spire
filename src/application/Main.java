package application;
	
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * The main class the runs the game.
 * 
 * @author Sterling + Brayden
 */
public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		primaryStage.setTitle("Dice the Spire");
		new SceneManager(primaryStage).showMainMenu();
		
	}

	public static void main(String[] args) {
		launch(args);
	}
}
