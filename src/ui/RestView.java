package ui;

import application.GameController;
import entity.Player;
import entity.Player.Stat;


/**
 * Handles the player's choices and button actions during a rest event.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Sterling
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
	 * Heals the player for one third of the player max hp
	 */
	public void rest() {
		player.heal(player.getMaxHealth() / 3);
		game.showMap();
	}

}
