package entity;

import java.util.Random;

/**
 * Describes and performs attacks by both Player and Enemies.
 * 
 * @author sterling + Brayden
 */

public record AttackAction(int diceCount, int diceSides, int bonus) implements EnemyAction {

	private static final Random rng = new Random();
	
	@Override
	public String describe() {
		return "Intends to attack with " + diceCount + "d" + diceSides + (bonus > 0 ? "+" + bonus : "");
	}

	@Override
	public String perform(Player target) {
		int total = bonus;
		for (int i = 0; i < diceCount; i++) {
			total += rng.nextInt(1, diceSides + 1);
		}
		int taken = target.takeDamage(total);
		int blocked = total - taken;
		return "attacks for " + total + " damage" + (blocked > 0 ? " (" + blocked + " blocked)" : "") + ".";
	}
}
