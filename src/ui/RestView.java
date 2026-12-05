package ui;

import application.GameController;
import entity.Player;
import event.RestEvent;
import event.EventType;

/**
 * Handles the player's choices and button actions during a rest event.
 * 
 * @author sterling
 */

public class RestView implements GameAware{
	
	private GameController game;
	private Player player; 
	private RestEvent restEvent = new RestEvent(EventType.REST);

	@Override
	public void setGame(GameController game) {
		this.game = game;
		player = game.getPlayer();
		
	}
	
	/**
	 * Upgrades attack dice + modifier
	 */
	public void upgradeAttack() {
		restEvent.upgradeAttack(player);
		game.showMap();
	}
	
	/**
	 * Upgrades Heal dice + modifier
	 */
	public void upgradeHeal() {
		restEvent.upgradeHeal(player);
		game.showMap();
	}
	
	/**
	 * Upgrades Defence dice  modifier
	 */
	public void upgradeDefence() {
		restEvent.upgradeDefence(player);
		game.showMap();
	}
	
	/**
	 * Heals for a percentage health declared in RestEvent
	 */
	public void rest() {
		restEvent.rest(player);
		game.showMap();
	}

}
