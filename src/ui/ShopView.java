package ui;

import java.util.Random;

import application.GameController;
import entity.Player;
import entity.Player.Stat;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ShopView implements GameAware {

	private GameController game;
	private Player player;
	private final Random rng = new Random();
	@FXML private Label shopMessageLabel;
	@FXML private Label attackCostLabel;
	@FXML private Label healCostLabel;
	@FXML private Label defendCostLabel;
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
		attackCost = rng.nextInt(20, 31);
		attackCostLabel.setText("Price: " + attackCost);
		healCost = rng.nextInt(20, 31);
		healCostLabel.setText("Price: " + healCost);
		defendCost = rng.nextInt(20, 31);
		defendCostLabel.setText("Price: " + defendCost);

	}

	public void purchaseAttack() {
		if(player.get(Stat.GOLD) >= attackCost && attackPurchased == false){
			player.change(Stat.GOLD, -attackCost);
			player.change(Stat.ATTACK_DICE, 1);
			shopMessageLabel.setText("Attack Upgraded");
			attackPurchased = true;
			
		}else if(attackPurchased == true) {
			shopMessageLabel.setText("Sold Out");
			}else {
			shopMessageLabel.setText("Not enough gold!");
		}
	}
	
	public void purchaseHeal() {
		if(healPurchased == true) {
			shopMessageLabel.setText("Sold Out!");

		}
		if(player.get(Stat.GOLD) >= healCost && healPurchased == false){
			player.change(Stat.GOLD, -healCost);
			player.change(Stat.HEAL_DICE, 1);
			shopMessageLabel.setText("Heal Upgraded");
			healPurchased = true;

		}else if(healPurchased == true) {
			shopMessageLabel.setText("Sold Out!");
			}else {
			shopMessageLabel.setText("Not enough gold!");
			}
	}

	public void purchaseDefense(){
		if(defendPurchased == true) {
			shopMessageLabel.setText("Sold Out!");

		}
		if(player.get(Stat.GOLD) >= defendCost && defendPurchased == false){
			player.change(Stat.GOLD, -defendCost);
			player.change(Stat.DEFEND_DICE, 1);
			shopMessageLabel.setText("Defence Upgraded");
			defendPurchased = true;

		}else if(defendPurchased == true) {
			shopMessageLabel.setText("Sold Out!");
			}else {
			shopMessageLabel.setText("Not enough gold!");
			}
	}
	
	public void exitShop() {
		game.showMap();
	}


}
