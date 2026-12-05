package entity;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import entity.Player.Stat;


/**
 * This Class handles the battle system giving the player 3 action and the enemy one
 * tracks when the battle ends who won and which reward shall be distributed.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Brayden
 */
public class Battle {
	
	public static final int ACTIONS_PER_TURN = 3;
	
	private static final Stat[] DICE = { Stat.ATTACK_DICE, Stat.HEAL_DICE, Stat.DEFEND_DICE };
	
	private final Player player;
	private final Enemy enemy;
	private final Map<Stat, Integer> diceAtStart = new EnumMap<>(Stat.class);
	private final Random rng = new Random();
	private final List<DiceRoll> rolls = new ArrayList<>();
	
	private int actionsLeft = ACTIONS_PER_TURN;
	private boolean enemyTurnPending = false;
	private boolean over = false;
	private boolean playerWon = false;
	private List<RewardItem> rewardOptions = List.of();
	
	public Battle(Player player, Enemy enemy) {
		this.player = player;
		this.enemy = enemy;
		for (Stat s : DICE) {
			diceAtStart.put(s, player.get(s));
		}
		player.clearBlock();
	}
	
	public List<String> attack() {
		if (over) return new ArrayList<>();
		List<String> log = new ArrayList<>();
		int damage = player.attack();
		rolls.add(player.getLastRoll());
		enemy.takeDamage(damage);
		log.add("You attack " + enemy.getName() + " for " + damage + " damage.");
		return afterPlayerAction(log);
	}
	
	public List<String> defend(){
		if (over) return new ArrayList<>();
		List<String> log = new ArrayList<>();
		int amount = player.defend();
		rolls.add(player.getLastRoll());
		player.addBlock(amount);
		log.add("You brace yourself and gain " + amount + " block.");
		return afterPlayerAction(log);
	}
	
	public List<String> heal() {
		if (over) return new ArrayList<>();
		List<String> log = new ArrayList<>();
		int healed = player.heal();
		rolls.add(player.getLastRoll());
		log.add("You recover " + healed + " HP.");
		return afterPlayerAction(log);
	}
	
	private List<String> afterPlayerAction(List<String> log) {
		if (enemy.isDead()) {
			win(log);
			return log;
		}
		actionsLeft--;
		if (actionsLeft == 0) {
			enemyTurnPending = true;
		}
		
		return log;
	}
	
	public List<String> enemyTurn() {
		List<String> log = new ArrayList<>();
		if (over || !enemyTurnPending) return log;
		enemyTurnPending = false;
		
		log.add(enemy.takeTurn(player));
		if (enemy.getLastRoll() != null) {
			rolls.add(enemy.getLastRoll());
		}
		player.clearBlock();
		actionsLeft = ACTIONS_PER_TURN;
		if (player.getCurrentHealth() == 0) {
			over = true;
			restoreDice();
		}
		return log;
	}
	
	/**
	 * Rewards Gold and Items when battle is won
	 * @param log
	 */
	private void win(List<String> log) {
		over = true;
		playerWon = true;
		player.clearBlock();
		restoreDice();
		
		int gold = rewardGold();
		player.change(Stat.GOLD, gold);
		rewardOptions = switch (enemy.getTier()) {
			case MINION -> Reward.minionRewards();
			case ELITE -> Reward.eliteRewards();
			case BOSS -> Reward.bossRewards(enemy.getName());
		};
		
		log.add("You defeated " + (enemy.getTier() == EnemyType.BOSS ? "" : "the ") + enemy.getName() + "!");
		log.add("You found " + gold + " gold.");
	}
	
	private int rewardGold() {
		return switch (enemy.getTier()) {
			case MINION -> rng.nextInt(50, 101);
			case ELITE -> rng.nextInt(101, 201);
			case BOSS -> rng.nextInt(201, 301);
		};
	}
	
	private void restoreDice() {
		for (Stat s : DICE) {
			player.change(s, diceAtStart.get(s) - player.get(s));
		}
	}
	
	public List<DiceRoll> drainRolls() {
		List<DiceRoll> out = new ArrayList<>(rolls);
		rolls.clear();
		return out;
	}
	
	public Enemy getEnemy() 				   { return enemy; }
	public boolean isEnemyTurnPending()		   { return enemyTurnPending; }
	public boolean isOver()					   { return over; }
	public boolean playerWon()				   { return playerWon; }
	public int getActionsLeft()				   { return actionsLeft; }
	public List<RewardItem> getRewardOptions() { return rewardOptions; }
}
