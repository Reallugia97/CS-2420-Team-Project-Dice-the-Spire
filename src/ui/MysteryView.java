package ui;

import application.GameController;

import event.MysteryEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
/**
 * Displays mystery event descriptions, available choices, 
 * and the results of player decisions.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Brayden
 */
public class MysteryView implements GameAware {
	
	private static final String BUTTON_STYLE =
			"-fx-font-size: 28px; -fx-text-fill: #f5e6c4; -fx-background-color: #8b5a2b; "
			+ "-fx-background-radius: 6; -fx-border-color: #5a3d1e; -fx-border-width: 3; "
			+ "-fx-border-radius: 6; -fx-cursor: hand;";
	
	private static final String BUTTON_HOVER_STYLE =
			BUTTON_STYLE.replace("#8b5a2b", "#a06a35");
	
	@FXML private Label titleLabel;
	@FXML private Label descriptionLabel;
	@FXML private Label resultLabel;
	@FXML private VBox buttonBox;
	@FXML private ImageView backgroundImage;
	
	private GameController game;
	private MysteryEvent event;
	
	
	@Override
	public void setGame(GameController game) {
		this.game = game;
		this.event = game.getMysteryEvent();
		
		event.start(game.getPlayer());

		backgroundImage.setImage(
				ImageLoader.load("/images/backgrounds/mystery_" + event.getScenario().name().toLowerCase() + ".png"));
		titleLabel.setText(titleOf(event.getScenario()));
		descriptionLabel.setText(event.getDescription());
		showChoices();
	}

	private void showChoices() {
		buttonBox.getChildren().clear();
		
		if (event.isFinished()) {
			Button next = makeButton("Continue");
			next.setOnAction(_ -> game.showMap());
			buttonBox.getChildren().add(next);
			return;
		}
		
		for (MysteryEvent.Choice choice : event.getChoices()) {
			Button b = makeButton(choice.label());
			b.setOnAction(_ -> {
				resultLabel.setText(choice.run());
				showChoices();
			});
			buttonBox.getChildren().add(b);
		}
	}
	
	private Button makeButton(String text) {
		Button b = new Button(text);
		b.setPrefWidth(700);
		b.setStyle(BUTTON_STYLE);
		b.setOnMouseEntered(_ -> b.setStyle(BUTTON_HOVER_STYLE));
		b.setOnMouseExited(_ -> b.setStyle(BUTTON_STYLE));
		return b;
	}
	
	private String titleOf(MysteryEvent.Scenario s) {
		return switch (s) {
			case BLACKSMITH -> "The Blacksmith";
			case SUNKEN_TREASURE -> "Sunken Treasure";
			case POTION -> "Mysterious Potion";
		};
	}
}
