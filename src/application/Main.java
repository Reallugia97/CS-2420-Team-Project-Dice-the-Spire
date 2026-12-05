package application;
	
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * The main class the runs the game.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Sterling + Brayden
 */
public class Main extends Application {
	
	@Override
	public void start(Stage stage) {
		stage.setTitle("Dice the Spire");
		new GameController(stage).showMainMenu();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
