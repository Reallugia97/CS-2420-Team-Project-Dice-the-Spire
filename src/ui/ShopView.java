package ui;

import java.util.Random;

import application.GameController;
import entity.Player;
import entity.Player.Stat;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ShopView implements GameAware {

	private GameController game;
	private Player player;
	private final Random rng = new Random();
	
	@FXML private Label shopMessageLabel;
	@FXML private Label attackCostLabel;
	@FXML private Label healCostLabel;
	@FXML private Label defendCostLabel;
	@FXML private Button attackButton;
	@FXML private Button healButton;
	@FXML private Button defendButton;
	
	private int attackCost;
	private int healCost;
	private int defendCost;
	private boolean attackPurchased = false;
	private boolean healPurchased = false;
	private boolean defendPurchased = false;

	@Override
	public void setGame(GameController game) {
		this.game = game;
		player = game.getPlayer();
		
		attackCost = rng.nextInt(50, 126);
		healCost = rng.nextInt(50, 126);
		defendCost = rng.nextInt(50, 126);
		
		attackCostLabel.setText("Price: " + attackCost);
		healCostLabel.setText("Price: " + healCost);
		defendCostLabel.setText("Price: " + defendCost);
		
		refreshButtons();

	}

	public void purchaseAttack() {
		player.change(Stat.GOLD, -attackCost);
		player.change(Stat.ATTACK_DICE, 1);
		shopMessageLabel.setText("Attack Upgraded");
		attackPurchased = true;
		refreshButtons();
	}

	public void purchaseHeal() {
		player.change(Stat.GOLD, -healCost);
		player.change(Stat.HEAL_DICE, 1);
		shopMessageLabel.setText("Heal Upgraded");
		healPurchased = true;
		refreshButtons();
	}

	public void purchaseDefense() {
		player.change(Stat.GOLD, -defendCost);
		player.change(Stat.DEFEND_DICE, 1);
		shopMessageLabel.setText("Defense Upgraded");
		defendPurchased = true;
		refreshButtons();
	}
	
	public void exitShop() {
		game.showMap();
	}
	
	private void refreshButtons() {
		updateButton(attackButton, attackPurchased, attackCost);
		updateButton(healButton, healPurchased, healCost);
		updateButton(defendButton, defendPurchased, defendCost);
	}
	
	private void updateButton(Button button, boolean purchased, int cost) {
		if (purchased) {
			button.setText("Sold Out");
			button.setDisable(true);
		} else {
			button.setText("Purchase");
			button.setDisable(player.get(Stat.GOLD) < cost);
		}
	}

}
