package view.umbrella;

import javax.swing.ImageIcon;
import javax.swing.JButton;

import utils.constants.UmbrellaConstants;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 ) 
 *
 */
public class UmbrellaButton extends JButton implements UmbrellaInterface {
	
	private static final long serialVersionUID = -1201812958333291839L;
	
	private ImageIcon image = new ImageIcon(this.getClass().getResource(UmbrellaConstants.UMBRELLA_ICON));
	
	// Rappresenta l'identificativo univoco dell'ombrello
	private final int umbrellaID; 

	
	// Getter getter per id dell'ombrello
	public int getUmbrellaID() {
		return new Integer(umbrellaID);
	}


	public UmbrellaButton(int umbrellaID) {
		super();
		this.setIcon(this.image);
		this.umbrellaID = umbrellaID;
		
	}

	@Override
	public void checkAvailability() {
		
		
	}
	

}
