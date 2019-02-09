package model;

import utils.Position;

public class Cot implements Equipment{

	private Size size;
	private Position position;
	private double cost;	
	
	public Cot(final Size size, final Position position, final double cost) {
		this.size = size;
		this.position = position;
		this.cost = cost;
	}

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

	@Override
	public boolean isAlreadyOccupied() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void rent() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void giveBack() {
		// TODO Auto-generated method stub
		
	}
}
