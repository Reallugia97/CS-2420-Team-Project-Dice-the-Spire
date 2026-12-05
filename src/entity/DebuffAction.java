package entity;

import entity.Player.Stat;

/**
 * This class describes and performs debuff attacks which are specifically for 
 * the enemy to use against the player
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Brayden
 */
public record DebuffAction(Stat stat, double percent) implements EnemyAction {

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
		int cut = Math.max(1, (int) Math.round(before * percent));
		target.change(stat, -cut);
		int actual = before - target.get(stat);
		if (actual == 0) {
			return "casts a debuff, but it has no effect.";
		}
		return "weakens you. Your " + statName() + " drops by " + actual + " this battle.";
	}

}
