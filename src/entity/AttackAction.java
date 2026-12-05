package entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Describes and performs attacks by both Player and Enemies.
 * 
 * @author sterling + Brayden
 */

public record AttackAction(int diceCount, int diceSides, int bonus) implements EnemyAction {

	private static final Random rng = new Random();
	
	public DiceRoll roll() {
		List<Integer> values = new ArrayList<>();
		for (int i = 0; i < diceCount; i++) {
			values.add(rng.nextInt(1, diceSides + 1));
		}
		return new DiceRoll(false, diceSides, values, bonus);
	}
	
	@Override
	public String perform(Player target) {
		return perform(target, roll());
	}
	
	
	public String perform(Player target, DiceRoll roll) {
		int total = bonus;
		for (int v : roll.values()) {
			total += v;
		}
		int taken = target.takeDamage(total);
		int blocked = total - taken;
		return "attacks for " + total + " damage" + (blocked > 0 ? " (" + blocked + " blocked)" : "") + ".";
	}
	
	@Override
	public String describe() {
		return "Intends to attack with " + diceCount + "d" + diceSides + (bonus > 0 ? "+" + bonus : "");
	}
}
