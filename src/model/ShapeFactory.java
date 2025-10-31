package model;

public class ShapeFactory {
	public static Shape createShape(String shape, Double x, Double y) {
		if (shape.equals("RECT"))
		return new Rectangle(x, y);
		
		if (shape.equals("SQRT"))
			return new Square(x);
					
			else
				return null;
	}
}
