package model;

public class Cot implements Equipment{

	private Size size;
	private Position position;
	private double cost;	
	
	public Cot(final Size size, final Position position, final double cost) {
		this.size = size;
		this.position = position;
		this.cost = cost;
	}

	@Override
	public Size getSize() {
		return this.size;
	}

	@Override
	public Position getPosition() {
		return this.position;
	}

	@Override
	public double getCost() {
		return this.cost;
	}
}
