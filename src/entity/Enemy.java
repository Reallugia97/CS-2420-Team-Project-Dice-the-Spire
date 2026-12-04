package entity;

import java.util.ArrayList;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import edu.princeton.cs.algs4.StdRandom;

public class Enemy {
	private static final double HEALTH_PER_LEVEL = 0.15; // +15% health per level
	private static final double ATTACK_CHANCE = 0.67; // 67% chance it will attack, otherwise it will use a debuff
	private static final double TURN_SCALE = 0.08; // +8% die size per enemy turn so far
	private static final double LEVEL_SCALE = 0.08; // +8% die size per level
	private static final int MAX_DICE = 3;
	private static final int[] DEFAULT_SIDES = {0, 10, 6, 4};
	private final int SCALER = 1;
	
	private final String name;
	private final EnemyType tier;
	private final int maxHealth;
	private final int level;
	private final List<DebuffAction> debuffs;
	private static final Random rng = new Random();
	
	private int currentHealth;
	private int turn = 0;
	private EnemyAction nextAction;
	
	public Enemy(String name, EnemyType tier, int baseHealth, List<DebuffAction> debuffs, int level) {
		this.name = name;
		this.tier = tier;
		this.level = level;
		this.debuffs = List.copyOf(debuffs);
		this.maxHealth = (int) Math.round(
				baseHealth * tier.getHealthMult() * (1 + HEALTH_PER_LEVEL * level));
		this.currentHealth = maxHealth;
		chooseNextAction();
	}
	
	public String takeTurn(Player target) {
		String result = name + " " + nextAction.perform(target);
		turn++;
		chooseNextAction();
		return result;
	}
	
	private void chooseNextAction() {
		boolean attack = debuffs.isEmpty() || rng.nextDouble() < ATTACK_CHANCE;
		nextAction = attack ? rollAttack() : debuffs.get(rng.nextInt(debuffs.size()));
	}
	
	private AttackAction rollAttack() {
		int count = 1 + rng.nextInt(MAX_DICE);
		double variation = rng.nextDouble(0.90, 1.11);
		double scale = variation * (1 + turn * TURN_SCALE) * (1 + level * LEVEL_SCALE) * tier.getDamageMult();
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
}
