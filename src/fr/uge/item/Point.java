package fr.uge.item;

/**
 * record for the point
 */
public record Point(int x,int y) {
	
  @Override
  public String toString() {
    return "(" + x + "," + y + ")";
  }
}
