package event;

import entity.Player;
import entity.Player.Stat;

public class RestEvent extends Event {
	
	private int upgradeAmount = 2;

	public RestEvent(EventType type) {
		super(type);
		// TODO Auto-generated constructor stub
	}

	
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
	
	@Override
	public void execute(Player player) {
		// TODO Auto-generated method stub

	}
}
