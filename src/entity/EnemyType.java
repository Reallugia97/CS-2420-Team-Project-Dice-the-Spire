package entity;

/**
 * Defines different enemy tiers available through the game
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Sterling + Brayden 
 */
public enum EnemyType {
	MINION(1.0, 1.0), 
	ELITE(1.85, 1.25), 
	BOSS(2.0, 1.25);
	
	private final double healthMult;
	private final double damageMult;
	
	EnemyType(double healthMult, double damageMult) {
		this.healthMult = healthMult;
		this.damageMult = damageMult;
	}
	
	
	public double getHealthMult() {
		return healthMult;
	}
	
	
	public double getDamageMult() {
		return damageMult;
	}
}
