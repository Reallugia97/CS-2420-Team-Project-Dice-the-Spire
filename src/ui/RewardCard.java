package ui;

import entity.Player;
import entity.Reward;
import entity.Reward.Tier;
import entity.RewardItem;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

/**
 * A card showing one reward, with a glow that depends on the tier of reward.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Brayden B
 */
public class RewardCard extends VBox {
	
	private final RewardItem item;
	private final Label descriptionLabel = new Label();
	private final Button button = new Button();
	
	public RewardCard(RewardItem item, Player player, String priceText, String buttonText) {
		this.item = item;
		
		getStyleClass().add("shop-card");
		setAlignment(Pos.CENTER);
		setSpacing(12);
		setMinWidth(470);
		setPrefWidth(470);
		setMaxWidth(USE_PREF_SIZE);
		
		Label nameLabel = new Label(item.name());
		nameLabel.getStyleClass().add("card-text");
		nameLabel.setWrapText(true);
		nameLabel.setMaxWidth(410);
		nameLabel.setTextAlignment(TextAlignment.CENTER);
		
		descriptionLabel.getStyleClass().add("card-text");
		descriptionLabel.setWrapText(true);
		descriptionLabel.setMaxWidth(410);
		descriptionLabel.setTextAlignment(TextAlignment.CENTER);
		
		getChildren().addAll(nameLabel, descriptionLabel);
		
		if (priceText != null) {
			Label priceLabel = new Label(priceText);
			priceLabel.getStyleClass().add("card-price");
			getChildren().addAll(priceLabel);
		}
		
		button.setText(buttonText);
		button.getStyleClass().addAll("menu-button", "card-button");
		button.setPrefWidth(320);
		getChildren().add(button);
		
		Tier tier = Reward.tierOf(item);
		if (tier != Tier.LOW) {
			DropShadow glow = new DropShadow(45, tier == Tier.MEDIUM ? Color.web("#3fa7ff") : tier == Tier.HIGH ? Color.web("#ffd23f") : Color.web("#ff2438"));
			glow.setSpread(0.35);
			setEffect(glow);
		}
		
		refresh(player);
	}
	
	public void refresh(Player player) {
		descriptionLabel.setText(Reward.describe(item, player));
	}
	
	public Button getButton()   { return button; }
	public RewardItem getItem() { return item; }
}
