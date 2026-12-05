package entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

import entity.Player.Stat;

/**
 * Handles the reward system which has lists of different reward tiers
 * this includes rewards dropped form enemies, and randomly generated 
 * items from the lists into the shop. Applies the bonuses to the player 
 * and describes difference.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Brayden
 */
public class Reward {
	
	public enum Tier {
		LOW, MEDIUM, HIGH, BOSS
	}
	
	private static final Random rng = new Random();
	
	private static final List<RewardItem> LOW_POOL = List.of(
			new RewardItem("Rusty Sword", Stat.ATTACK_DICE, 2),
			new RewardItem("Chipped Axe", Stat.ATTACK_DICE, 1),
			new RewardItem("Worn Dagger", Stat.ATTACK_DICE, 1),
			new RewardItem("Rusty Chestplate", Stat.DEFEND_DICE, 2),
			new RewardItem("Dented Shield", Stat.DEFEND_DICE, 1),
			new RewardItem("Leather Boots", Stat.DEFEND_DICE, 1),
			new RewardItem("Cracked Vial", Stat.HEAL_DICE, 1));
			
	private static final List<RewardItem> MEDIUM_POOL = List.of(
			new RewardItem("Iron Greatsword", Stat.ATTACK_DICE, 3),
			new RewardItem("Whetstone", Stat.ATTACK_MODIFIER, 2),
			new RewardItem("Weighted Hilt", Stat.ATTACK_MODIFIER, 1),
			new RewardItem("Iron Chestplate", Stat.DEFEND_DICE, 3),
			new RewardItem("Treaded Boots", Stat.DEFEND_MODIFIER, 1),
			new RewardItem("Parrying Gauntlets", Stat.DEFEND_MODIFIER, 2),
			new RewardItem("Supply Pouch", Stat.HEAL_DICE, 2),
			new RewardItem("Ruby Amulet", Stat.HEAL_MODIFIER, 1));
	
	private static final List<RewardItem> HIGH_POOL = List.of(
			new RewardItem("Dragonbone Katana", Stat.ATTACK_DICE, 5),
			new RewardItem("Quickdraw Sheath", Stat.ATTACK_MODIFIER, 3),
			new RewardItem("Dragonscale Armor", Stat.DEFEND_DICE, 5),
			new RewardItem("Cloak of Warding", Stat.DEFEND_MODIFIER, 3),
			new RewardItem("Ambrosia", Stat.HEAL_DICE, 4),
			new RewardItem("Phoenix Feather", Stat.HEAL_MODIFIER, 2));

	private static final Map<String, List<RewardItem>> BOSS_POOL = Map.of(
			"Malakor of the Twin Scythes", List.of(
					new RewardItem("Malakor's Twin Scythes", Stat.ATTACK_DICE, 8),
					new RewardItem("Shroud of the Reaper", Stat.DEFEND_MODIFIER, 5),
					new RewardItem("Souls of the Dead", Stat.HEAL_MODIFIER, 4)));
	
	private Reward() {}
	
	public static List<RewardItem> shopStock() {
		return roll(6, 75, 20, 5);
	}
	
	public static List<RewardItem> minionRewards() {
		return roll(3, 75, 20, 5);
	}
	
	public static List<RewardItem> eliteRewards() {
		return roll(3, 0, 60, 40);
	}
	
	public static List<RewardItem> bossRewards(String bossName) {
		List<RewardItem> fixed = BOSS_POOL.get(bossName);
		return fixed != null ? fixed : roll(3, 0, 0, 100); // if boss name is null, the just get 3 high tier rewards
	}
	
	private static List<RewardItem> roll(int count, int lowPercent, int mediumPercent, int highPercent) {
		List<RewardItem> lowLeft = new ArrayList<>(LOW_POOL);
		List<RewardItem> mediumLeft = new ArrayList<>(MEDIUM_POOL);
		List<RewardItem> highLeft = new ArrayList<>(HIGH_POOL);
		
		List<RewardItem> picks = new ArrayList<>();
		while (picks.size() < count) {
			int low = lowLeft.isEmpty() ? 0 : lowPercent;
			int medium = mediumLeft.isEmpty() ? 0 : mediumPercent;
			int high = highLeft.isEmpty() ? 0 : highPercent;
			int total = low + medium + high;
			if (total == 0) {
				break;
			}
			
			int r = rng.nextInt(total);
			List<RewardItem> source = r < low ? lowLeft : r < low + medium ? mediumLeft : highLeft;
			picks.add(source.remove(rng.nextInt(source.size())));
		}
		return picks;
	}
	
	public static Tier tierOf(RewardItem item) {
		for (List<RewardItem> bossPool : BOSS_POOL.values()) {
			if (bossPool.contains(item)) return Tier.BOSS;
		}
		if (HIGH_POOL.contains(item)) return Tier.HIGH;
		if (MEDIUM_POOL.contains(item)) return Tier.MEDIUM;
		return Tier.LOW;
	}
	
	public static void apply(RewardItem item, Player player) {
		player.change(item.buffType(), item.buffAmount());
		
		switch (item.name()) {
			case "Worn Dagger"		 -> player.addWeapon(Player.Weapon.DAGGER);
			case "Chipped Axe" 		 -> player.addWeapon(Player.Weapon.AXE);
			case "Rusty Sword"		 -> player.addWeapon(Player.Weapon.SWORD);
			case "Iron Greatsword"   -> player.addWeapon(Player.Weapon.GREATSWORD);
			case "Dragonbone Katana" -> player.addWeapon(Player.Weapon.KATANA);
			default -> {}
		}
	}
	
	public static String describe(RewardItem item, Player player) {
		Stat stat = item.buffType();
		String name = stat.name();
		String kind = name.substring(0, name.indexOf('_')).toLowerCase();
		if (name.endsWith("_DICE")) {
			int now = player.get(stat);
			return "Improve " + kind + " die: d" + now + " -> d" + (now + item.buffAmount());
		}
		return "+" + item.buffAmount() + " to every " + kind + " roll";
	}
	
	public static int rollPrice(Tier tier) {
		return switch(tier) {
			case LOW -> rng.nextInt(50, 126);
			case MEDIUM -> rng.nextInt(126, 251);
			case HIGH -> rng.nextInt(251, 401);
			default -> 999999;
		};
	}
}
