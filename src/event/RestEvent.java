package event;

import entity.Player;
import entity.Player.Stat;
/**
 * Handles dice upgrades and health restoration available during a rest event.
 * 
 * @author sterling + Brayden
 */
public class RestEvent extends Event {
	
	private int upgradeAmount = 2;

	public RestEvent(EventType type) {
		super(type);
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
		player.heal(player.getMaxHealth() * 0.30);
	}
	
	@Override
	public void execute(Player player) {
		// TODO Auto-generated method stub

	}
}
