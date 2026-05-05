package fr.uge.item;

import java.util.HashSet;
import java.util.Set;

/**
 * class to implement the shape of the item
 */

public class Shape {
	
  private Set<Point> shape;
  private int numberRotation;
  
  public Shape () {
    this.shape = new HashSet<Point>();
    this.numberRotation = 0;
    
  }
 
  /**
   *  create a shape of rectangle
   *  @param int x
   *  @param int y
   */
  public void createRectangle(int x, int y) {
    shape.clear();
    for (int k = 0 ; k < x ; k++) {
      for (int m = 0 ; m < y ; m++) {
        shape.add(new Point(k,m));
      }
    }
  }
  
  /**
   * create the shape of a L
   */
  public void createL() {
    shape.clear();
    shape.add(new Point(0,0)); 
    shape.add(new Point(1,0)); 
    shape.add(new Point(2,0)); 
    shape.add(new Point(0,1));
  }
  
  /**
   * create the shape of a 1 1 square
   */
  public void createSingle() {
    shape.clear();
    shape.add(new Point(0,0));
  }
  
  /**
   * create the shape of a light
   */
  public void createLight() {
  	shape.clear();
    shape.add(new Point(0,0));
    shape.add(new Point(1,0));
    shape.add(new Point(1,1));
    shape.add(new Point(2,1));
  	
  }
  
  public String toString() {
    StringBuilder res = new StringBuilder();
    var separator = "";
    for (var elem:shape) {
      res.append(separator).append(elem);
      separator = "\n";
    }
    return res.toString();
  }
  
  /**
   * return a copy of points
   * @param set of point
   */
  public Set<Point> points() {
    return Set.copyOf(shape);
  }
  
  /**
   * static method to create a single shape
   * @return a shape
   */
  public static Shape single() {
	  Shape s = new Shape();
	  s.createSingle();
	  return s;
  }
  
  /**
   * create a rectangle
   * @param int x
   * @param int y
   * @return shape 
   */
  public static Shape rectangle(int x,int y) {
	  Shape r = new Shape();
	  r.createRectangle(x,y);
	  return r;
  }
  
  /**
   * static method to create the L shape
   * @return shape
   */
  public static Shape L() {
  	Shape s = new Shape();
  	s.createL();
  	return s;
  }
  /**
   * static method to create the light shape
   * @return shape
   */
  public static Shape Light() {
  	Shape l = new Shape();
  	l.createLight();
  	return l;
  }
  
  /**
   * static method to create a random shape
   * @return shape
   */
  public static Shape randomShape() {
  	int num = (int)(Math.random()*4);
  	return switch(num) {
  	case 0 -> Shape.L();
  	case 1 -> Shape.rectangle(3, 1);
  	case 2 -> Shape.rectangle(1, 3);
  	default-> Shape.Light();
  	};
  }
  
  /**
   * rotation of the item (90 degrees)
   */
  public void rotation() {
    HashSet<Point> newShape = new HashSet<Point>();
    int minX = 0;
    int minY = 0;
    for (var s : shape) {
    	int newX = s.y();
    	int newY = -s.x();
      if (newX < minX) 
      	minX = newX;
      if (newY < minY) 
      	minY = newY;
      newShape.add(new Point(newX, newY));
    }
    HashSet<Point> newShapeDecale = new HashSet<Point>();
    for (var s : newShape) {
    	newShapeDecale.add(new Point(s.x() - minX, s.y() - minY));
    }
    this.shape = newShapeDecale;
    this.numberRotation = (this.numberRotation + 1) % 4;
  }
  
  /**
   * return the number of rotation
   * @return int
   */
  public int numberRotation() {
  	return this.numberRotation;
  }
  
}
