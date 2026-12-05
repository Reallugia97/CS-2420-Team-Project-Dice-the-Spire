package ui;

import entity.Player;
import entity.Reward;
import entity.RewardItem;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.util.List;

import application.GameController;
import entity.Battle;
import entity.Enemy;
import entity.EnemyType;

/**
 * 	Manages the battle interface, including player actions, enemy information,
 *  combat logs, and reward selection.
 * 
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
	
	private GameController game;
	private Player player;
	private Battle battle;
	private Enemy enemy;
	
	@Override
	public void setGame(GameController game) {
		this.game = game;
		this.player = game.getPlayer();
		this.battle = game.getBattle();
		this.enemy = battle.getEnemy();
		
		backgroundImage.setImage(loadImage("/images/backgrounds/battle_" + enemy.getTier().name().toLowerCase() + ".png"));
		enemyImage.setImage(loadImage("/images/enemies/" + enemy.getName().toLowerCase().replace(' ', '_') + ".png"));
		
		enemyNameLabel.setText(enemy.getName());
		logLabel.setText(enemy.getTier() == EnemyType.BOSS ? "" : "A " + enemy.getName() + " appeared!");
		refresh();
	}
	
	@FXML private void attack() { show(battle.attack()); }
	@FXML private void defend() { show(battle.defend()); }
	@FXML private void heal()   { show(battle.heal()); }
	
	/**
	 * Shows the lines from this action, then refreshs GUI
	 * @param lines
	 */
	private void show(List<String> lines) {
		logLabel.setText(String.join("\n", lines));
		refresh();
		
		if (battle.isOver() && battle.playerWon()) {
			PauseTransition pause = new PauseTransition(Duration.seconds(0.9));
			pause.setOnFinished(_ -> showRewards());
			pause.play();
		}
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
		actionBox.setDisable(battle.isOver());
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
