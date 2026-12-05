package event;

import java.util.ArrayList;

import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

import edu.princeton.cs.algs4.Queue;
import entity.Player;
import entity.Player.Stat;
/**
 *Selects mystery scenarios and manages player choices,
 * rewards, and negative effects.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Sterling + Brayden
 */
public class MysteryEvent {
	
	public enum Scenario {
		BLACKSMITH, SUNKEN_TREASURE, POTION
	}
	
	public record Choice(String label, Supplier<String> action) {
		public String run() {
			return action.get();
		}
	}
	private final Random rng = new Random();
	private final Queue<Scenario> eventPool = new Queue<>();
	private final List<Choice> choices = new ArrayList<>();
	
	private Scenario scenario;
	private String description;
	private int redives = 0;
	private boolean finished;
	

	public MysteryEvent() {
		fillPool();
	}
	
	public void fillPool() {
		List<Scenario> scenarios = new ArrayList<>(List.of(Scenario.values()));
		Collections.shuffle(scenarios, rng);
		for (Scenario s : scenarios) {
			eventPool.enqueue(s);
		}
	}

	public void start(Player player) {
		scenario = eventPool.dequeue();
		eventPool.enqueue(scenario);
		
		choices.clear();
		redives = 0;
		finished = false;
		
		switch (scenario) {
			case BLACKSMITH -> startBlacksmith(player);
			case SUNKEN_TREASURE -> startSunkenTreasure(player);
			case POTION -> startPotion(player);
		}
	}
	
	public Scenario getScenario() {
		return scenario;
	}
	
	public String getDescription() {
		return description;
	}
	
	public List<Choice> getChoices() {
		return choices;
	}
	
	public boolean isFinished() {
		return finished;
	}
	
	private void startBlacksmith(Player player) {
		description = "As you are walking along the path, you hear shouting up ahead. "
				+ "As you get closer you see a blacksmith getting attacked by a skeleton and to his left you see his workstation.";

		choices.add(new Choice("Save him", () -> {
			int attack = rng.nextInt(1, 4);
			int defend = rng.nextInt(1, 4);
			player.change(Stat.ATTACK_MODIFIER, attack);
			player.change(Stat.DEFEND_MODIFIER, defend);
			finished = true;
			return "You knock out the skeleton. The blacksmith thanks you by upgrading your equipment. "
					+ "You gained the blacksmiths blessing, your attack and defend rolls gained a +" + attack + " and +"
					+ defend + " modifier respectivly.";
		}));

		choices.add(new Choice("Search his workspace", () -> {
			int gold = rng.nextInt(150, 351);
			player.change(Stat.GOLD, gold);
			finished = true;
			return "You leave the blacksmith to his fate and search his workspace, finding " + gold + " gold coins.";
		}));
		
	}
	
	private void startPotion(Player player) {
		description = "You find a dusty skeleton laying on the floor, a vibrant purple potion is in its hand.";
		
		choices.add(new Choice("Drink the potion", () -> {
			finished = true;
			if (rng.nextInt(2) == 1) {
				int attack = rng.nextInt(1, 6);
				int defend = rng.nextInt(1, 6);
				int heal = rng.nextInt(1, 6);
				
				player.change(Stat.ATTACK_DICE, attack);
				player.change(Stat.DEFEND_DICE, defend);
				player.change(Stat.HEAL_DICE, heal);

				return "As you drink the potion you feel a rush of energy though your body. Your attack, heal, and defend dice were improved by "
						+ attack + ", " + heal + ", and " + defend + " respectivly.";
			} else {
				int loss = player.getMaxHealth() / 5;
				player.changeMaxHealth(-loss);
				
				return "As you drink the potion you feel a sharp pain down your back. You lost 20% of your max hp (" + loss + ").";
			}
		}));
		
		choices.add(new Choice("Leave it", () -> {
			finished = true;
			int heal = 2;
			player.change(Stat.HEAL_DICE, heal);
			return "You leave the skeleton and its potion in peace. A warmth settles over you, as if the spirit of the dead is thanking you. "
					+ "Your heal die has improved by " + heal + ".";

		}));
	}
	
	private void startSunkenTreasure(Player player) {
		description = "You find a lake with something shining at the bottom.";
		
		choices.add(new Choice("Dive into the lake", () ->{
			int gold = rng.nextInt(75, 151);
			player.change(Stat.GOLD, gold);
			
			choices.clear();
			choices.add(diveAgainChoice(player));
			choices.add(leaveLakeChoice());
			return "You dive into the lake, the water is freezing cold. "
					+ "As you swim down you find an old treasure chest filled with gold. "
					+ "You take as much as you can carry and swim back up. You gained " + gold + " gold.";
		}));
		
		choices.add(leaveLakeChoice());
	}
	
	private Choice diveAgainChoice(Player player) {
		return new Choice("Dive back in and collect more gold", () -> {
			redives++;
			int gold = rng.nextInt(75, 151) + (20 * redives);
			int damage = 5 * redives;
			player.change(Stat.GOLD, gold);
			player.takeDamage(damage);
			return "The water is freezing, you take " + damage
					+ " damage. You grab more gold and swim back up. You gained " + gold + " gold.";
		});
	}
	
	private Choice leaveLakeChoice() {
		return new Choice("Leave", () -> {
			finished = true;
			return "You leave the lake behind.";
		});
	}
}
