package shapes;

import custom.Drawable;

public class Rectangle implements Drawable {
	
	private double length, breadth;	

	public Rectangle() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Rectangle(double length, double breadth) {
		super();
		this.length = length;
		this.breadth = breadth;
	}

	@Override
	public void drawShape() {
		System.out.println("in the draw shape of rectangle");
	}
	
	@Override
	public double calArea() {
		return length*breadth;
	}

	public void m1() {
		
	}
	
}
