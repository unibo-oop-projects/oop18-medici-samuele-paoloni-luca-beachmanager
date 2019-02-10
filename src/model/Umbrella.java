package model;

import utils.Position;
import utils.constants.UmbrellaConstants.UmbrellaSize;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
 *
 *         Classe che rappresenta Ombrelloni in spiaggia
 */
public class Umbrella implements Equipment {

	private Position position;
	private boolean isOccupied;

	private UmbrellaSize size;

	/**
	 * 
	 * @param position
	 * @param cost
	 */
	public Umbrella(Position position, UmbrellaSize size) {
		this.position = position;
		this.isOccupied = false;
		this.size = size;
	}

	@Override
	public double getCost() {
		return new Double(this.size.getValue().getSecond());
	}

	@Override
	public Position getPosition() {
		return new Position(this.position);
	}

	@Override
	public boolean isAlreadyOccupied() {
		return new Boolean(this.isOccupied);
	}

	@Override
	public void rent() {
		this.isOccupied = true;

	}

	@Override
	public void giveBack() {
		this.isOccupied = false;

	}

}
