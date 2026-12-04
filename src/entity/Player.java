package entity;


import java.util.EnumMap;

import java.util.Map;
import java.util.Random;   
/**
 * This class generates the all the things needed for the player to progress through the game
 * It stores and tracks information essential for the players journey through the game.
 * 
 * @author Sterling + Brayden
 */
public class Player {
	public enum Stat {
		GOLD(0),
		ATTACK_DICE(1),
		HEAL_DICE(1),
		DEFEND_DICE(1),
		ATTACK_MODIFIER(0),
		HEAL_MODIFIER(0),
		DEFEND_MODIFIER(0);
		
		private final int min;
		
		Stat(int min){
			this.min = min;
		}
		
		public int getMin() {
			return min;
		}
	}
	
	private int maxHealth;
	private int currentHealth;
	private int currentDefense = 0;
	private final Map<Stat, Integer> stats = new EnumMap<>(Stat.class);
	private final Random rng = new Random();
	private Runnable onChange = () -> {};
	private Runnable onDeath = () -> {};
	private boolean deathReported = false;
	
	public Player() {
		this(50, 50, 100, 6, 6, 6, 0, 0, 0);
	}
	
	public Player(int maxHealth, int currentHealth, int gold, int attackDice,
			int healDice, int defendDice, int attackModifier, int healModifier, int defendModifier) {
		this.maxHealth = maxHealth;
		this.currentHealth = currentHealth;
		
		stats.put(Stat.GOLD, gold);
		stats.put(Stat.ATTACK_DICE, attackDice);
		stats.put(Stat.HEAL_DICE, healDice);
		stats.put(Stat.DEFEND_DICE, defendDice);
		stats.put(Stat.ATTACK_MODIFIER, attackModifier);
		stats.put(Stat.HEAL_MODIFIER, healModifier);
		stats.put(Stat.DEFEND_MODIFIER, defendModifier);
	}
	
	/**
	 * returns a random number between 1 and the size of the dice
	 * as a integer to do damage
	 * 
	 * @return
	 */
	public int attack() {
		return rng.nextInt(1, get(Stat.ATTACK_DICE) + 1);
	}
	
	/**
	 * Heals a an amount equal to i to currentHealth
	 * does not go over max health
	 * @param i
	 */
	public void heal(int i) {
		if(currentHealth + i > maxHealth)
			currentHealth = maxHealth;
		else {
			currentHealth += i;
		}
		onChange.run();
	}
	
	/**
	 * returns a random number between 1 and the size of the dice
	 * as a integer to heal
	 * 
	 * @return
	 */
	public int heal() {
		int healAmount = rng.nextInt(1, get(Stat.HEAL_DICE) + 1);
		heal(healAmount);
		return healAmount;
	}
	
	/**
	 * returns a random number between 1 and the size of the dice
	 * as a integer to defend
	 * 
	 * @return
	 */
	public int defend() {
		return currentDefense += rng.nextInt(1, get(Stat.DEFEND_DICE) + 1);
	}

	/**
	 * Removes a an amount equal to i from currentHealth
	 * @param i
	 */
	public void takeDamage(int i) {
		if(currentDefense > 0) {
			i -= currentDefense;
			if(i < 0) {
				i = 0;
			}
		}
		currentHealth = Math.max(0, currentHealth - i);
		onChange.run();
		if (currentHealth == 0 && !deathReported) {
			deathReported = true;
			onDeath.run();
		}
	}
	
	public void setOnDeath(Runnable onDeath) {
		this.onDeath = onDeath;
	}
	
	public void setOnChange(Runnable onChange) {
		this.onChange = onChange;
	}

	public int getMaxHealth() {
		return maxHealth;
	}
	
	public int getCurrentHealth() {
		return currentHealth;
	}

	public void changeMaxHealth(int amount) {
		maxHealth = Math.max(1, maxHealth + amount);
		currentHealth = Math.min(currentHealth, maxHealth);
		onChange.run();
	}
	
	public int get(Stat stat) {
		return stats.get(stat);
	}
	
	public void change(Stat stat, int amount) {
		stats.put(stat, Math.max(stat.getMin(), stats.get(stat) + amount));
		onChange.run();
	}
}
