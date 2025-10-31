package view;

import model.Rectangle;
import model.Shape;
import model.ShapeFactory;
import model.Square;

public class Main {

	public static void main(String[] args) {
        
		Shape shape = ShapeFactory.createShape("RECT", 5.0, 10.0);
        System.out.println("Área Rectangulo: " + shape.getArea());

        shape = ShapeFactory.createShape("SQRT", 3.0, 0.0);
        System.out.println("Área Square: " + shape.getArea());
    }
}