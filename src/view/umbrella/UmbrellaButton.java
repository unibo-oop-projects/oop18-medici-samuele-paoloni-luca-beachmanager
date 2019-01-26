package view.umbrella;

import javax.swing.ImageIcon;
import javax.swing.JButton;

import utils.Position;
import utils.constants.UmbrellaConstants;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 ) 
 *
 */
public class UmbrellaButton extends JButton implements UmbrellaInterface {
	
	private static final long serialVersionUID = -1201812958333291839L;
	
	private ImageIcon image = new ImageIcon(this.getClass().getResource(UmbrellaConstants.UMBRELLA_ICON));
	
	// Rappresenta la posizione dell'ombrello ( univoca ) 
	private Position position;

	public UmbrellaButton(int row, int column) {
		super();
		
		this.setIcon(this.image);
		
		this.position = new Position(row, column);
		
		
	}

	@Override
	public void openBookingPanel() {
		// 
		
	}


}
