package event;

import entity.Player;
import entity.Player.Stat;

public class RestEvent {
	
	private int upgradeAmount = 2;
	
	public void upgradeAttack(Player player) {
		player.change(Stat.ATTACK_DICE, upgradeAmount);
	}
	
	public void upgradeHeal(Player player) {
		player.change(Stat.HEAL_DICE, upgradeAmount);
	}
	
	public void upgradeDefence(Player player) {
		player.change(Stat.DEFEND_DICE, upgradeAmount);
	}
	
	public void rest(Player player) {
		player.heal(player.getMaxHealth() / 3);
	}
}
