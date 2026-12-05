package ui;

import application.GameController;
import entity.Player;
import entity.Player.Stat;


/**
 * Handles the player's choices and button actions during a rest event.
 * 
 * @author sterling
 */

public class RestView implements GameAware{
	
	private GameController game;
	private Player player; 
	private int upgradeAmount = 2;


	@Override
	public void setGame(GameController game) {
		this.game = game;
		player = game.getPlayer();
		
	}
	
	/**
	 * Upgrades attack dice + modifier
	 */
	public void upgradeAttack() {
		player.change(Stat.ATTACK_MODIFIER, upgradeAmount);
		game.showMap();
	}
	
	/**
	 * Upgrades Heal dice + modifier
	 */
	public void upgradeHeal() {
		player.change(Stat.HEAL_MODIFIER, upgradeAmount);
		game.showMap();
	}
	
	/**
	 * Upgrades Defence dice  modifier
	 */
	public void upgradeDefence() {
		player.change(Stat.DEFEND_MODIFIER, upgradeAmount);
		game.showMap();
	}
	
	/**
	 * Heals for a percentage health declared in RestEvent
	 */
	public void rest() {
		player.heal(player.getMaxHealth() * 0.30);
		game.showMap();
	}

}
