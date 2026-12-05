package entity;

import java.util.List;
import java.util.Random;

import entity.Player.Stat;

/**
 Manages an enemy's health, difficulty scaling,
  combat actions, and current state.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Sterling + Brayden
 */
public class Enemy {
	
	// Overall difficulty adjustment
	private static final double HEALTH_SCALE = 1.0;
	private static final double DAMAGE_SCALE = 1.0;
	
	// Specific difficulty tuning
	private static final int BASE_HEALTH = 9; // minion HP at level 0
	private static final double HEALTH_PER_LEVEL = 0.44; 
	private static final double HEALTH_PER_LEVEL_SQ = 0.001;
	private static final double DAMAGE_PER_LEVEL = 0.09;
	private static final double DAMAGE_PER_LEVEL_SQ = 0.008;
	private static final double DAMAGE_PER_TURN = 0.03;
	private static final double ATTACK_CHANCE = 0.67; // 67% chance it will attack, otherwise it will use a debuff
	private static final double DEBUFF_PERCENT = 0.25;
	private static final int MAX_DICE = 3;
	private static final int[] DEFAULT_SIDES = {0, 10, 6, 3};
	
	private final String name;
	private final EnemyType tier;
	private final int maxHealth;
	private final int level;
	private final List<Stat> debuffStats;
	private static final Random rng = new Random();
	
	private int currentHealth;
	private int turn = 0;			// how many turns the enemy has taken, used for dificulty scaling
	private EnemyAction nextAction;
	private DiceRoll lastRoll;
	
	public Enemy(String name, EnemyType tier, double healthFactor, List<Stat> debuffStats, int level) {
		this.name = name;
		this.tier = tier;
		this.level = level;
		this.debuffStats = List.copyOf(debuffStats);
		double growth = 1 + HEALTH_PER_LEVEL * level + HEALTH_PER_LEVEL_SQ * level * level;
		this.maxHealth = (int) Math.round(
				BASE_HEALTH * healthFactor * tier.getHealthMult() * growth * HEALTH_SCALE);
		this.currentHealth = maxHealth;
		chooseNextAction();
	}
	
	public String takeTurn(Player target) {
		String result;
		if (nextAction instanceof AttackAction attack) {
			lastRoll = attack.roll();
			result = name + " " + attack.perform(target, lastRoll);
		} else {
			lastRoll = null;
			result = name + " " + nextAction.perform(target);
		}
		turn++;
		chooseNextAction();
		return result;
	}
	
	private void chooseNextAction() {
		boolean attack = debuffStats.isEmpty() || rng.nextDouble() < ATTACK_CHANCE;
		if (attack) {
			nextAction = rollAttack();
		} else {
			Stat stat = debuffStats.get(rng.nextInt(debuffStats.size()));
			nextAction = new DebuffAction(stat, DEBUFF_PERCENT);
		}
	}
	
	private AttackAction rollAttack() {
		int count = 1 + rng.nextInt(MAX_DICE);
		double variation = rng.nextDouble(0.90, 1.11);
		double levelFactor = 1 + DAMAGE_PER_LEVEL * level + DAMAGE_PER_LEVEL_SQ * level * level;
		double scale = variation 
				* (1 + turn * DAMAGE_PER_TURN) 
				* levelFactor 
				* tier.getDamageMult()
				* DAMAGE_SCALE;
		int sides = Math.max(2, (int) Math.round(DEFAULT_SIDES[count] * scale));
		return new AttackAction(count, sides, 0);
	}
	
	public void takeDamage(int amount) {
		currentHealth = Math.max(0, currentHealth - amount);
	}
	
	public boolean isDead() {
		return currentHealth <= 0;
	}
	public EnemyAction getNextAction() { return nextAction; }
	public String getName() 		   { return name; }
	public EnemyType getTier() 	   	   { return tier; }
	public int getMaxHealth() 	  	   { return maxHealth; }
	public int getCurrentHealth() 	   { return currentHealth; }
	public DiceRoll getLastRoll()      { return lastRoll; }
}
