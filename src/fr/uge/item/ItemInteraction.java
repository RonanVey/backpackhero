package fr.uge.item;

import fr.uge.backpack.Backpack;

/**
 * interaction between items
 */
public class ItemInteraction {
	/**
	 *  return an int which is the bonus damages based of the items in the backpack
	 *  @param an item
	 *  @param backpack
	 *  @return int bonus damages
	 */
	public static int getDamageBonus(Item item, Backpack backpack) {
		return switch(item.passif()) {
		case EMPTY_CASE_BONUS -> emptyCaseBonus(item,backpack);
		case SOLO_MELEE_WEAPON -> soloMeleeWeaponBonus(item,backpack);
		default -> 0;
		};
	}
	/**
	 *  return an int which is the bonus protections based of the items in the backpack
	 *  @param an item
	 *  @param backpack
	 *  @return int bonus protection
	 */
	public static int getProtectionBonus(Item item, Backpack backpack) {
		return switch(item.passif()) {
		case EMPTY_CASE_BONUS -> emptyCaseBonus(item,backpack);
		default -> 0;
		};
	}
	
	/**
	 * return the number of emptycase in the backpack
	 * @param item
	 * @param backpack
	 * @return int number of emptycase
	 */
	public static int emptyCaseBonus(Item item, Backpack backpack) {
		return backpack.emptyCase();
	}
	
	/**
	 * renvoie les damages bonus si l'item est le seul de son type dans le sac 
	 * return bonus damage if the item is the only type of it in the backpack. Example : only one sword 
	 * @param item
	 * @param backpack
	 * @return int damage bonus
	 */
	public static int soloMeleeWeaponBonus(Item item, Backpack backpack) {
		if (!(item instanceof MeleeWeapon))
			return 0;
		int count = 0;
		for (var ite:backpack.itemOrigins().keySet()) {
			if (ite instanceof MeleeWeapon) {
				count++;
			}
		}
		if (count == 1) {
			return 10;
		}
		return 0;
	}
}
