package ui;

import application.GameController;
import javafx.scene.control.Label;

public class ShopView implements GameAware {

	private GameController game;
	
	//@FXML
	private Label goldLabel;


	@Override
	public void setGame(GameController game) {
		this.game = game;
	}

	public void purchaseAttack() {

	}

	public void purchaseDefense() {

	}

	public void purchaseHeal() {

	}

	public void exitShop() {
		game.showMap();
	}


}
