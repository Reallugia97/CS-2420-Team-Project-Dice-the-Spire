package entity;

import java.util.ArrayList;

import java.util.Arrays;
import edu.princeton.cs.algs4.StdRandom;

public class Enemy {
	private final int BASE_HEALTH = 30;
	private final int SCALER = 1;
	
	private String name;
	private EnemyType tier;
	private int maxHealth = BASE_HEALTH * SCALER;
	private int currentHealth;
	private int attackPower;
	private ArrayList<String>  actions;
	
	public Enemy(String name, EnemyType tier, int maxHealth, int currentHealth, int attackPower, ArrayList<String> actions) {
		super();
		this.name = name;
		this.tier = tier;
		this.maxHealth = maxHealth;
		this.currentHealth = currentHealth;
		this.attackPower = attackPower;
		this.actions = actions;
	}
	
	public void takeDamage(int i) {
		currentHealth -= i;
		if(currentHealth <= 0) {
			isDead();
		}
	}
	
	public String chooseAction() {
		ArrayList<String> actions = new ArrayList<>(Arrays.asList("Attack", "Defend", "Debuff"));
		int index = StdRandom.uniformInt(actions.size());
		String action = actions.get(index);
		return action;
	}
	
	public boolean isDead() {
		if(currentHealth <= 0) {
			return true;
		}
		return false;
	}
	//TODO Maybe make this void
}
