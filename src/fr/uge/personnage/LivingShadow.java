package fr.uge.personnage;

import java.util.Objects;
/**
 * class implementing the LivingShadow enemy
 */
public class LivingShadow implements Enemy{
	private int HP;
	private final int damage;
	private int protection;
	private boolean isDead;
	private int nextAction;
	private int xpGiven;
	private StatusEffect statusEffect = StatusEffect.NONE;
	private int statusDuration = 0;
	private final int HPMax;
	public LivingShadow() {
		this.HP=30;
		this.HPMax = 30;
		this.damage=5;
		this.protection = 0;
		this.isDead = false;
		this.nextAction = 1;
		this.xpGiven = 50;
	}

	/**
	 * get the damage
	 * @return int damage
	 */
	public int getDamage() {
		return damage;
	}

	/**
	 * return if the enemy is dead
	 * @return boolean
	 */
	public boolean isDead() {
		if(HP<=0) 
			return true;
		return false;
	}
	
	/**
	 * action of the enemy protection or attack
	 * @param hero 
	 */
	public void action(Hero hero) {
		Objects.requireNonNull(hero);
		if(nextAction==1) 
			hero.takeDmg(damage());
		else  
			protection += 3;
	}
	
	/**
	 * get the protection
	 * @return int protection
	 */
	public int protection() {
		return protection;
	}
	
	/**
	 * get the HP
	 * @return int HP
	 */
	public int HP() {
		return this.HP;
	}
	
	/**
	 * enemy get damaged
	 * @param int received damage
	 */
	public void takeDmg(int degatRecu) {
    if (degatRecu <= 0)
        return ;

    int degatsRestants = degatRecu;

    if (protection > 0) {
      if (protection >= degatsRestants) {
      	protection -= degatsRestants;
      	degatsRestants = 0;
      } 
      else {
      	degatsRestants -= protection;
      	protection = 0;
      }
    }

    if (degatsRestants > 0) 
    	HP -= degatsRestants;

    if (HP <= 0)
    	this.isDead = true;
	}
	
	/**
	 * announce the action of the enemy based on random
	 * @return int action
	 */
	public int announceAction() {
		int act = (int)(Math.random()*2);
		if (act == 1)
			nextAction = 1;
		else 
			nextAction = 0;
		return act;
	}
	
	/**
	 * get the nextAction
	 * @return int nextAction
	 */
	public int nextAction() {
		return nextAction;
	}
	
	/**
	 *  get the xpGiven
	 *  @return int xpGiven
	 */
	public int xpGiven() {
		return xpGiven;
	}

	/**
	 * get the damage 
	 * @return int damage
	 */
	public int damage() {
		if (statusEffect == StatusEffect.WEAKEN)
			return damage/2;
		return damage;
	}
	
	
	/**
	 *  apply the status to the enemy
	 *  @param statusEffect 
	 *  @param int duration of the effect
	 */
	public void applyStatus(StatusEffect statusEffect, int duration) {
		Objects.requireNonNull(statusEffect);
		this.statusEffect = statusEffect;
		this.statusDuration = duration;
	}
	
	
	/**
	 * get the status effect
	 * @return StatusEffect
	 */
	public StatusEffect statusEffect() {
		return statusEffect;
	}
	
	
	/**
	 * different interaction based of the statuseffect,freeze for one turn, damage/2 or bleeding
	 */
	public void handleStatusEffect() {
		if (statusDuration > 0) {
			switch(statusEffect) {
			case BLEEDING -> {
					this.HP -= 2;
				}
			case WEAKEN -> {
				}
			};
			statusDuration--;
			if (statusDuration == 0)
				this.statusEffect = StatusEffect.NONE;
			if (this.HP <= 0) {
				this.isDead = true;
			}
			
		}
	}
	
	/**
	 * Get hp max of the enemy
	 * @return int HPMAX
	 */
	public int HPMax() {
		return HPMax;
	}
}