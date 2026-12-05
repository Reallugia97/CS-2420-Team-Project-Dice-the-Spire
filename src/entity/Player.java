package entity;


import java.util.EnumMap;

import java.util.Map;
import java.util.Random;   
/**
 * Stores and manages the player's stats throughoy the game,
 * including health, gold, block, dice sizes, and dice modifiers.
 * Handles the player's combat actions and stat changes.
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
	private int block = 0;
	private final Map<Stat, Integer> stats = new EnumMap<>(Stat.class);
	private static final Random rng = new Random();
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
	
	// ------ Rolls ------
	
	/**
	 * Rolls the attack die plus its modifier and returns the result
	 */
	public int attack() {
		return rng.nextInt(1, get(Stat.ATTACK_DICE) + 1) + get(Stat.ATTACK_MODIFIER);
	}
	
	/**
	 * Rolls defend die plus its modifier and returns the result
	 */
	public int defend() {
		return rng.nextInt(1, get(Stat.DEFEND_DICE) + 1) + get(Stat.DEFEND_MODIFIER);
	}
	
	/**
	 * Rolls heal die plus its modifier, heals, then returns how much health was restored
	 */
	public int heal() {
		int healAmount = rng.nextInt(1, get(Stat.HEAL_DICE) + 1) + get(Stat.HEAL_MODIFIER);
		int before = currentHealth;
		heal(healAmount);
		return currentHealth-before;
	}
	
	// ------ Health ------
	
	/**
	 * Heals a an amount equal to i to currentHealth
	 * does not go over max health
	 * @param i
	 */
	public void heal(double i) {
		if(currentHealth + i > maxHealth)
			currentHealth = maxHealth;
		else {
			currentHealth += i;
		}
		onChange.run();
	}

	/**
	 * Removes a an amount equal to i from currentHealth
	 * @param i
	 */
	public int takeDamage(int i) {
		int absorbed = Math.min(block, i);
		block -= absorbed;
		int throughDamage = i - absorbed;
		currentHealth = Math.max(0, currentHealth - throughDamage);
		onChange.run();
		if (currentHealth == 0 && !deathReported) {
			deathReported = true;
			onDeath.run();
		}
		return throughDamage;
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
	
	// ------ Block ------
	
	public void addBlock(int amount) {
		block += amount;
		onChange.run();
	}
	
	public void clearBlock() {
		block = 0;
		onChange.run();
	}
	
	public int getBlock() {
		return block;
	}
	
	// ------ Stats ------
	
	public int get(Stat stat) {
		return stats.get(stat);
	}
	
	public void change(Stat stat, int amount) {
		stats.put(stat, Math.max(stat.getMin(), stats.get(stat) + amount));
		onChange.run();
	}
	
	// ------ Callbacks ------
	
	public void setOnDeath(Runnable onDeath) {
		this.onDeath = onDeath;
	}
	
	public void setOnChange(Runnable onChange) {
		this.onChange = onChange;
	}
}
