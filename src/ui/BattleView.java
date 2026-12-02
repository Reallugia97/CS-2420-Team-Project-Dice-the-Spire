package ui;

import entity.Player;
import entity.Enemy;

public class BattleView {
	
	public void attack(Player player, Enemy enemy) {
		int dmg = player.attack();
		enemy.takeDamage(dmg);
	}
	
	public void defend(Player player) {
		player.defend();
	}

	public void heal(Player player) {
		player.heal();
	}
	
	public void stats() {
		//TODO
	}
}
