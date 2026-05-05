package fr.uge.item;

import java.util.List;

import fr.uge.personnage.StatusEffect;

/**
 * class for the creation of item
 */
public class ItemCreation {
	
	private static final List<Item> COMMON_ITEM =List.of(
			new Sword("SwordCommon",Shape.rectangle(3, 1),1,(int)(5*Rarity.COMMON.rarityDamage()),Rarity.COMMON,Passif.NONE,StatusEffect.NONE),
			new Bow ("BowCommon",Shape.rectangle(3,1),3,(int)(10*Rarity.COMMON.rarityDamage()),Rarity.COMMON,Passif.EMPTY_CASE_BONUS),
			new Helmet("HelmetCommon",Shape.rectangle(1, 1),(int)(0+Rarity.COMMON.rarityProtection()),1,Rarity.COMMON,Passif.NONE),
			new Wand("WandCommon",Shape.rectangle(2, 1),2,(int)(7*Rarity.COMMON.rarityDamage()),Rarity.COMMON,Passif.NONE),
			new Arrow("ArrowCommon",Rarity.COMMON),
			new Shield("ShieldCommon",Shape.rectangle(2, 2),2+Rarity.COMMON.rarityProtection(),2,Rarity.COMMON,Passif.NONE)
			);
	private static final List<Item> RARE_ITEM = List.of(
			new Sword("SwordRare",Shape.rectangle(3, 1),1,(int)(5*Rarity.RARE.rarityDamage()),Rarity.RARE,Passif.NONE,StatusEffect.BLEEDING),
			new Bow ("BowRare",Shape.rectangle(3,1),3,(int)(10*Rarity.RARE.rarityDamage()),Rarity.RARE,Passif.NONE),
			new Helmet("HelmetRare",Shape.rectangle(1, 1),(int)(0+Rarity.RARE.rarityProtection()),1,Rarity.RARE,Passif.NONE),
			new Wand("WandRare",Shape.rectangle(2, 1),2,(int)(7*Rarity.RARE.rarityDamage()),Rarity.RARE,Passif.NONE),
			new Shield("ShieldRare",Shape.rectangle(2, 2),2+Rarity.RARE.rarityProtection(),2,Rarity.RARE,Passif.SOLO_PROTECTION),
			new Key("KEY",Shape.rectangle(1, 1)),
			new ManaStone(2,Shape.rectangle(1, 1)),
			new Axe("WoodenAxe,",Shape.L(),1,40,Rarity.COMMON,Passif.EMPTY_CASE_BONUS,StatusEffect.WEAKEN)
			);
	private static final List<Item> LEGENDARY_ITEM = List.of(
			new Sword("SwordLegendary",Shape.rectangle(3, 1),1,(int)(5*Rarity.LEGENDARY.rarityDamage()),Rarity.LEGENDARY,Passif.EMPTY_CASE_BONUS,StatusEffect.FREEZE),
			new Bow ("BowLegendary",Shape.rectangle(3,1),3,(int)(10*Rarity.LEGENDARY.rarityDamage()),Rarity.LEGENDARY,Passif.NONE),
			new Helmet("HelmetLegendary",Shape.rectangle(1, 1),(int)(0+Rarity.LEGENDARY.rarityProtection()),1,Rarity.LEGENDARY,Passif.NONE),
			new Wand("WandLegendary",Shape.rectangle(2, 1),2,(int)(7*Rarity.LEGENDARY.rarityDamage()),Rarity.LEGENDARY,Passif.NONE),
			new Shield("ShieldLegendary",Shape.rectangle(2, 2),2+Rarity.LEGENDARY.rarityProtection(),2,Rarity.LEGENDARY,Passif.NONE)
			);
			
	/**
	 *  return a random item based on the floor
	 *  @return an item 
	 */
	public static Item randomItem(int floor) {
    Rarity rarity = Rarity.random(floor);

    List<Item> items = switch (rarity) {
        case COMMON -> COMMON_ITEM;
        case RARE -> RARE_ITEM;
        case LEGENDARY -> LEGENDARY_ITEM;
    };

    int i = (int) (Math.random() * items.size());
    return items.get(i);
}
	

}
