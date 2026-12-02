package ui;

import application.SceneManager;
import javafx.scene.control.Label;
import javafx.fxml.FXML;

public class ShopView implements SceneAware {

	private SceneManager sceneManager;
	
	//@FXML
	private Label goldLabel;

	@Override
	public void setSceneManager(SceneManager sceneManager) {
		this.sceneManager = sceneManager;
	}

	public void purchaseAttack() {

	}

	public void purchaseDefense() {

	}

	public void purchaseHeal() {

	}

	public void exitShop() {
		sceneManager.showMap();
	}

}
