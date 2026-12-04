package entity;

public enum EnemyType {
	MINION(1.0, 1.0), 
	ELITE(1.75, 1.25), 
	BOSS(3.0, 1.5);
	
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
