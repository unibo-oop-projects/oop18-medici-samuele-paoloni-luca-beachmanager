package view.umbrella;

import javax.swing.JButton;
import utils.Pair;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 ) 
 *
 */
public class UmbrellaButton extends JButton implements UmbrellaInterface {
	
	private static final long serialVersionUID = -1201812958333291839L;
	
	// Rappresenta la posizione dell'ombrello
	private Pair<Integer, Integer> position;
	
	// Rappresenta l'identificativo univoco dell'ombrello
	private final int umbrellaID; 
	
	public Pair<Integer, Integer> getPosition() {
		return position;
	}

	
	// Getter getter per id dell'ombrello
	public int getUmbrellaID() {
		return new Integer(umbrellaID);
	}


	public UmbrellaButton(int umbrellaID) {
		super();
		this.umbrellaID = umbrellaID;
	}

	@Override
	public void checkAvailability() {
		
		
	}
	

}
