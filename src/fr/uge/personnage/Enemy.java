package fr.uge.personnage;

/**
 * interface of the enemy
 */
public interface Enemy {
	
	public abstract int HP();
	public abstract int protection();
	public abstract void takeDmg(int damage);
	public abstract boolean isDead();
	public abstract void action(Hero hero);
	public abstract int announceAction();
	public abstract int nextAction();
	public abstract int xpGiven();
	public abstract int damage();
	public abstract void applyStatus(StatusEffect statusEffect, int duration);
	public abstract void handleStatusEffect();
	public abstract StatusEffect statusEffect();
	public abstract int HPMax();
	
}