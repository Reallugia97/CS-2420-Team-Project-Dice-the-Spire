package ui;

import java.util.ArrayList;
import java.util.List;
import application.GameController;
import entity.Player;
import entity.Player.Stat;
import entity.Reward;
import entity.RewardItem;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

/**
 * Manages the shop interface, item purchases,
 * prices, and item availability.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Brayden + Sterling
 */
public class ShopView implements GameAware {
	
	@FXML private GridPane cardGrid;
	@FXML private Label shopMessageLabel;

	private GameController game;
	private Player player;
	private final List<RewardItem> stock = new ArrayList<>();
	private final List<RewardCard> cards = new ArrayList<>();
	private final List<Integer> prices = new ArrayList<>();
	private boolean[] sold;

	/**
	 * Generates items to go in the shop in a grid pattern
	 */
	@Override
	public void setGame(GameController game) {
		this.game = game;
		player = game.getPlayer();
		
		stock.addAll(Reward.shopStock());
		sold = new boolean[stock.size()];
		
		for (int i = 0; i < stock.size(); i++) {
			RewardItem item = stock.get(i);
			int price = Reward.rollPrice(Reward.tierOf(item));
			prices.add(price);
			
			RewardCard card = new RewardCard(item, player, "Price: " + price + " gold", "Buy");
			final int index = i;
			card.getButton().setOnAction(_ -> buy(index));
			cards.add(card);
			cardGrid.add(card, i % 3, i / 3); // three cars per row
		}
		refreshButtons();
	}
	
	private void buy(int index) {
		int price = prices.get(index);
		player.change(Stat.GOLD, -price);
		Reward.apply(stock.get(index), player);
		sold[index] = true;
		shopMessageLabel.setText("Bought " + stock.get(index).name() + "!");
		refreshButtons();
	}
	
	/**
	 * Disables each card's button when it is sold out or too expensive.
	 */
	private void refreshButtons() {
		for (int i = 0; i < cards.size(); i++) {
			RewardCard card = cards.get(i);
			card.refresh(player);
			if (sold[i]) {
				card.getButton().setText("Sold Out");
				card.getButton().setDisable(true);
			} else {
				card.getButton().setText("Buy");
				card.getButton().setDisable(player.get(Stat.GOLD) < prices.get(i));
			}
		}
	}
	
	@FXML
	public void exitShop() {
		game.showMap();
	}
}
