package entity;

/**
 * Defines different enemy tiers available through the game
 * 
 * @author sterling + Brayden 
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
	
	/**
	 * 
	 * gets the Health Multiplier for enemy
	 * @return
	 */
	public double getHealthMult() {
		return healthMult;
	}
	
	/**
	 * Gets the Damage multiplier for enemy
	 * @return
	 */
	public double getDamageMult() {
		return damageMult;
	}
}
