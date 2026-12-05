package entity;

public interface EnemyAction {
	
	/**
	 * Show enemy's intent
	 */
	String describe();
	
	/**
	 * Apply the action to the player and give text for battle log
	 */
	String perform(Player target);
}
