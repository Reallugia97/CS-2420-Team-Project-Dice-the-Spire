package entity;

import java.util.List;
import java.util.Random;

import entity.Player.Stat;

public final class Enemies {
	
	private static final Random rng = new Random();
	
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
		return new Enemy("Skeleton", EnemyType.MINION, 12, List.of(new DebuffAction(Stat.ATTACK_DICE, -1)), level);
	}

	private static Enemy elite(int level) {
		return new Enemy("Bone Knight", EnemyType.ELITE, 22,
				List.of(new DebuffAction(Stat.ATTACK_DICE, -1), new DebuffAction(Stat.DEFEND_DICE, -1)), level);
	}

	private static Enemy boss(int level) {
		return new Enemy("Malakor of the Twin Scythes", EnemyType.BOSS, 35,
				List.of(new DebuffAction(Stat.ATTACK_DICE, -1), new DebuffAction(Stat.DEFEND_DICE, -1),
						new DebuffAction(Stat.HEAL_DICE, -1)),
				level);
	}
}
