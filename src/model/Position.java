package model;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it (Mat. 0000718877)
 *
 */
public class Position {

	/**
	 * Rappresenta la fila 
	 */
	private int row;
	
	/**
	 * Rappresenta il numero rispetto alla fila
	 */
	private int number;
	
	/**
	 * Costruttore della posizione
	 * @param row
	 * @param number
	 */
	public Position(final int row, final int number) {
		this.row = row;
		this.number = number;
	}
	
	/**
	 * @return Copia dell'ogetto posizione con i relativi valori
	 */
	public Position getCoordinates() {
		return new Position(this.row, this.number);
	}
}
