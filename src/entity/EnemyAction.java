package entity;

/**
 * Represents a generic action an enemy can take
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Brayden
 */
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
