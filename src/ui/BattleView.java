package ui;

import entity.Player;
import entity.Reward;
import entity.RewardItem;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

import application.GameController;
import entity.Battle;
import entity.DiceRoll;
import entity.Enemy;
import entity.EnemyType;

/**
 * 	Manages the battle interface, including player actions, enemy information,
 *  combat logs, and reward selection.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Brayden B
 */
public class BattleView implements GameAware {
	
	@FXML private ImageView backgroundImage;
	@FXML private ImageView enemyImage;
	@FXML private Label enemyNameLabel;
	@FXML private Label enemyHpLabel;
	@FXML private ProgressBar enemyHpBar;
	@FXML private Label intentLabel;
	@FXML private Label logLabel;
	@FXML private Label actionsLabel;
	@FXML private VBox actionBox;
	@FXML private StackPane rewardOverlay;
	@FXML private HBox rewardBox;
	@FXML private HBox diceBox;
	@FXML private ScrollPane logScroll;
	
	private GameController game;
	private Player player;
	private Battle battle;
	private Enemy enemy;
	private final Random rng = new Random();
	
	/**
	 * Sets up the Battle view with Player, Enemy, and Weapons
	 */
	@Override
	public void setGame(GameController game) {
		this.game = game;
		this.player = game.getPlayer();
		this.battle = game.getBattle();
		this.enemy = battle.getEnemy();
		
		String weapon = player.getBestWeapon().name().toLowerCase();
		backgroundImage.setImage(loadImage("/images/backgrounds/battle_background_" + weapon + ".png"));
		enemyImage.setImage(loadImage("/images/enemies/" + enemy.getName().toLowerCase().replace(' ', '_') + ".png"));
		
		enemyNameLabel.setText(enemy.getName());
		logLabel.setText(enemy.getTier() == EnemyType.BOSS ? "" : "A " + enemy.getName() + " appeared!");
		logLabel.heightProperty().addListener((_, _, _) -> logScroll.setVvalue(1.0));
		refresh();
	}
	
	@FXML private void attack() { act(battle::attack); }
	@FXML private void defend() { act(battle::defend); }
	@FXML private void heal()   { act(battle::heal); }
	
	private void act(Supplier<List<String>> action) {
		actionBox.setDisable(true);
		resolve(action, () -> {
			if (!battle.isEnemyTurnPending()) return;
			PauseTransition beat = new PauseTransition(Duration.millis(600));
			beat.setOnFinished(_ -> resolve(battle::enemyTurn, null));
			beat.play();
		});
	}
	/**
	 * Shows all the things that happened after a short delay
	 * @param action
	 * @param then
	 */
	private void resolve(Supplier<List<String>> action, Runnable then) {
		player.holdUpdates(true);
		List<String> lines = action.get();
		showDice(battle.drainRolls(), () -> {
			player.holdUpdates(false);
			show(lines);
			if (then != null) then.run();
		});
	}
	
	/**
	 * Shows the lines from this action, then refreshs GUI
	 * @param lines
	 */
	private void show(List<String> lines) {
		log(lines);
		refresh();
		
		if (battle.isOver() && battle.playerWon()) {
			PauseTransition pause = new PauseTransition(Duration.seconds(0.9));
			pause.setOnFinished(_ -> showRewards());
			pause.play();
		}
	}
	
	private void log(List<String> lines) {
		if (lines.isEmpty()) return;
		String text = String.join("\n", lines);
		String old = logLabel.getText();
		logLabel.setText(old == null || old.isEmpty() ? text : old + "\n" + text);
	}

	/**
	 * Updates GUI to represent current game state.
	 */
	private void refresh() {
		int max = enemy.getMaxHealth();
		int cur = enemy.getCurrentHealth();
		enemyHpLabel.setText("HP: " + cur + "/" + max);
		enemyHpBar.setProgress(max == 0 ? 0 : (double) cur / max);
		intentLabel.setText(battle.isOver() ? "" : enemy.getNextAction().describe());
		actionsLabel.setText("Actions left: " + battle.getActionsLeft() + "/" + Battle.ACTIONS_PER_TURN);
		actionBox.setDisable(battle.isOver() || battle.isEnemyTurnPending());
	}
	
	private Label makeDie(DiceRoll roll, int value, Runnable onLanded) {
		Label die = new Label();
		die.setAlignment(Pos.CENTER);
		die.setMinSize(150, 150);
		die.setPrefSize(150, 150);
		die.setMaxSize(150, 150);
		String color = roll.byPlayer() ? "#f7efd8" : "#e8a29a";
		die.setStyle("-fx-background-color: " + color + "; -fx-background-radius: 19;"
				+ "-fx-border-color: #5a3d1e; -fx-border-width: 5; -fx-border-radius: 19;"
				+ "-fx-font-size: 44px; -fx-font-weight: bold; -fx-text-fill: #3b2a14;");
		
		String bonus = roll.bonus() > 0 ? "+" + roll.bonus() : "";
		Timeline flicker = new Timeline(new KeyFrame(Duration.millis(60),
				_ -> die.setText(rng.nextInt(1, roll.sides() + 1) + bonus)));
		flicker.setCycleCount(12);
		flicker.setOnFinished(_ -> {
			die.setText(value + bonus);
			onLanded.run();
		});
		flicker.play();
		return die;
	}
	
	private void showDice(List<DiceRoll> rolls, Runnable onDone) {
		diceBox.getChildren().clear();
		int count = rolls.stream().mapToInt(r -> r.values().size()).sum();
		if (count == 0) {
			onDone.run();
			return;
		}
		int[] remaining = { count };
		Runnable oneLanded = () -> {
			if (--remaining[0] == 0) {
				PauseTransition beat = new PauseTransition(Duration.millis(350));
				beat.setOnFinished(_ -> onDone.run());
				beat.play();
			}
		};
		for (DiceRoll roll : rolls) {
			for (int value : roll.values()) {
				diceBox.getChildren().add(makeDie(roll, value, oneLanded));
			}
		}
	}
	
	/**
	 * Darkens screen and offers reward choices.
	 */
	private void showRewards() {
		rewardBox.getChildren().clear();
		for (RewardItem item : battle.getRewardOptions()) {
			RewardCard card = new RewardCard(item, player, null, "Choose");
			card.getButton().setOnAction(_ -> {
				Reward.apply(item, player);
				game.finishBattle();
			});
			rewardBox.getChildren().add(card);
		}
		rewardOverlay.setManaged(true);
		rewardOverlay.setVisible(true);
	}

	private static Image loadImage(String path) {
		var url = BattleView.class.getResource(path);
		return url == null ? null : new Image(url.toExternalForm());
	}
}
