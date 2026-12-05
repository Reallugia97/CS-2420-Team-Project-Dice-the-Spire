package entity;

import java.util.List;
import entity.Player.Stat;


/**
 * Creates enemy instances using predefined enemy
 * attributes and difficulty tiers.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Sterling + Brayden 
 */
public final class Enemies {
	
	private Enemies() {}
	
	public static Enemy create(EnemyType tier, int level) {
		return switch (tier) {
			case MINION -> minion(level);
			case ELITE -> elite(level);
			case BOSS -> boss(level);
		};
	}
	
	private static Enemy minion(int level) {
		// Can add more enemies here in the future and use rng to pick which one
		return new Enemy("Skeleton", EnemyType.MINION, 0.9, List.of(Stat.ATTACK_DICE, Stat.DEFEND_DICE, Stat.HEAL_DICE), level);
	}

	private static Enemy elite(int level) {
		return new Enemy("Bone Knight", EnemyType.ELITE, 1.0,
				List.of(Stat.ATTACK_DICE, Stat.DEFEND_DICE, Stat.HEAL_DICE), level);
	}

	private static Enemy boss(int level) {
		return new Enemy("Malakor of the Twin Scythes", EnemyType.BOSS, 1.0,
				List.of(Stat.ATTACK_DICE, Stat.DEFEND_DICE, Stat.HEAL_DICE),
				level);
	}
}
