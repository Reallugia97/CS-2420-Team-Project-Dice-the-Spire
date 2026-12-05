package ui;

import entity.Player;
import entity.Player.Stat;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Generates the HUD which displays all the stats like health, gold,
 * and dice sizes for the player in the top left corner of every 
 * screen, excluding menu, settings, and death screen.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Brayden
 */
public class HudView extends VBox {
	
	private static final String TEXT_STYLE = "-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #3b2a14;";
	private static final String BLOCK_ACTIVE = "-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #1f5f8b;";
	private static final String BLOCK_IDLE = "-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #8a7a5a;";
	
	private final Label hpLabel = new Label();
	private final Label blockLabel = new Label();
	private final Label goldLabel = new Label();
	private final Label attackLabel = new Label();
	private final Label healLabel = new Label();
	private final Label defendLabel = new Label();
	private final ProgressBar hpBar = new ProgressBar(1);
	
	private Player player;
	
	/**
	 * Creates the dimensions, styling, and layout of the HUD
	 * 
	 * @author sterling + Brayden
	 */
	public HudView() {
		setSpacing(10);
		setPadding(new Insets(14, 22, 14, 22));
		setStyle("-fx-background-color: radial-gradient(center 50% 50%, radius 80%, #e6d3a3, #c9a66b); "
				+ "-fx-background-radius: 12; -fx-border-color: #5a3d1e; -fx-border-width: 4; -fx-border-radius: 12;");
	
		setMouseTransparent(true);
		setMaxSize(USE_PREF_SIZE, USE_PREF_SIZE);
		
		hpBar.setPrefSize(220, 24);
		hpBar.setStyle("-fx-accent: #b3261e;");
		
		for (Label l : new Label[] {hpLabel, goldLabel, attackLabel, healLabel, defendLabel}) {
			l.setStyle(TEXT_STYLE);
		}
		
		HBox top = new HBox(16, hpLabel, hpBar, blockLabel);
		top.setAlignment(Pos.CENTER_LEFT);
		HBox bottom = new HBox(26, goldLabel, attackLabel, healLabel, defendLabel);
		bottom.setAlignment(Pos.CENTER_LEFT);
		
		getChildren().addAll(top, bottom);
	}
	
	/**
	 * Binds the HUD do the Player 
	 * @param player
	 */
	public void bind(Player player) {
		this.player = player;
		player.setOnChange(this::refresh);
		refresh();
	}
	
	/**
	 * Updates the HUD based on damage taken or upgrades earned
	 */
	private void refresh() {
		int max = player.getMaxHealth();
		int cur = player.getCurrentHealth();
		hpLabel.setText("HP: " + cur + "/" + max);
		hpBar.setProgress(max == 0 ? 0 : (double) cur / max);
		
		int block = player.getBlock();
		blockLabel.setText("Block: " + block);
		blockLabel.setStyle(block > 0 ? BLOCK_ACTIVE : BLOCK_IDLE);
		
		goldLabel.setText("Gold: " + player.get(Stat.GOLD));
		attackLabel.setText("ATK: " + dieText(Stat.ATTACK_DICE, Stat.ATTACK_MODIFIER));
		healLabel.setText("HEAL: " + dieText(Stat.HEAL_DICE, Stat.HEAL_MODIFIER));
		defendLabel.setText("DEF: " + dieText(Stat.DEFEND_DICE, Stat.DEFEND_MODIFIER));
	}
	
	/**
	 * Foramts a die and its modifier. ex. d6+2
	 */
	private String dieText(Stat dice, Stat modifier) {
		int mod = player.get(modifier);
		return "d" + player.get(dice) + (mod > 0 ? "+" + mod : mod < 0 ? String.valueOf(mod) : "");
	}
}
