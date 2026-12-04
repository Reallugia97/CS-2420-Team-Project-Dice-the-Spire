package entity;

import entity.Player.Stat;

public record DebuffAction(Stat stat, int amount) implements EnemyAction {

	private String statName() {
		return stat.name().toLowerCase().replace('_', ' ');
	}
	
	@Override
	public String describe() {
		return "Intends to debuff you";
	}

	@Override
	public String perform(Player target) {
		int before = target.get(stat);
		target.change(stat, amount);
		int change = target.get(stat) - before;
		if (change == 0) {
			return "casts a debuff, but it has no effect.";
		}
		return "weakens you. Your " + statName() + " drops by " + (-change) + " this battle.";
	}

}
