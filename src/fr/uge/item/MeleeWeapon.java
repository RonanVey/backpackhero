package fr.uge.item;

import fr.uge.personnage.StatusEffect;

/**
 * interface for the meleeweapon
 */
public interface MeleeWeapon extends Item{
	public abstract int damage();
	public abstract StatusEffect statusEffect();
}
