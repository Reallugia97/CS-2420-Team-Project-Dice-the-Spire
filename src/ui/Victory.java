package ui;

import application.GameController;
import entity.Player;
import entity.Player.Stat;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;

/**
 * Controls the logic of the victory screen
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Brayden + Sterling
 */
public class Victory implements GameAware{

	private GameController game;
	@FXML private Label bossLabel;
	@FXML private Label statsLabel;
	@FXML private HBox diceBox;
	
	@Override
	public void setGame(GameController game) {
		this.game = game;
		Player player = game.getPlayer();
		bossLabel.setText("You defeated " + game.getBattle().getEnemy().getName() + "!");
		statsLabel.setText("HP: " + player.getCurrentHealth() + "/" + player.getMaxHealth() + "     Gold: " + player.get(Stat.GOLD));
		addDie("Attack", player.get(Stat.ATTACK_DICE), player.get(Stat.ATTACK_MODIFIER));
		addDie("Heal", player.get(Stat.HEAL_DICE), player.get(Stat.HEAL_MODIFIER));
		addDie("Defend", player.get(Stat.DEFEND_DICE), player.get(Stat.DEFEND_MODIFIER));
	}
	
	private void addDie(String name, int sides, int bonus) {
		Label die = new Label("d" + sides + "\n" + (bonus > 0 ? "+" + bonus : ""));
		die.setAlignment(Pos.CENTER);
		die.setTextAlignment(TextAlignment.CENTER);
		die.setMinSize(150, 150);
		die.setPrefSize(150, 150);
		die.setMaxSize(150, 150);
		die.setStyle("-fx-background-color: #f7efd8; -fx-background-radius: 19;"
				+ "-fx-border-color: #5a3d1e; -fx-border-width: 5; -fx-border-radius: 19;"
				+ "-fx-font-size: 40px; -fx-font-weight: bold; -fx-text-fill: #3b2a14;");
		
		Label caption = new Label(name);
		caption.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill: #3b2a14;");
		
		VBox box = new VBox(8, die, caption);
		box.setAlignment(Pos.CENTER);
		diceBox.getChildren().add(box);
	}
	
	@FXML
	private void playAgain() {
		game.startNewGame();
	}
	
	@FXML
	private void returnToMenu() {
		game.showMainMenu();
	}

}
