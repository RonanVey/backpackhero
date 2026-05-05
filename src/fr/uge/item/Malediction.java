package fr.uge.item;

/**
 * implements the malediction
 */
public record Malediction(Shape shape) implements Item{

	/**
	 * gives us the name
	 * @return String name
	 */
	@Override
	public String name() {
		// TODO Auto-generated method stub
		return null;
	}
	/**
	 *  return the height
	 *  @return float height
	 */
	@Override
	public float height() {
	    float cell = 100f;
	    int maxY = 0;

	    for (Point p : shape.points()) {
	        if (p.y() > maxY) {
	            maxY = p.y();
	        }
	    }
	    return (maxY + 1) * cell;
	}
	
	/**
	 *  return width
	 *  @return float width
	 */
	@Override
	public float width() {
	    float cell = 100f;
	    int maxX = 0;

	    for (Point p : shape.points()) {
	        if (p.x() > maxX) {
	            maxX = p.x();
	        }
	    }
	    return (maxX + 1) * cell;
	}
	
	/**
	 *  return the energyPoint
	 *  @return int number of energypoint
	 */
	@Override
	public int energyPoint() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	/**
	 *  return the price
	 *  @return int price
	 */
	@Override
	public int price() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	/**
	 *  return the manacoast
	 *  @return int 
	 */
	@Override
	public int manaCost() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	/**
	 *  return the passif
	 *  @return passif 
	 */
	@Override
	public Passif passif() {
		// TODO Auto-generated method stub
		return null;
	}
	
	/**
	 *  return the rarity
	 *  @return rarity 
	 */
	@Override
	public Rarity rarity() {
		// TODO Auto-generated method stub
		return null;
	}

}
