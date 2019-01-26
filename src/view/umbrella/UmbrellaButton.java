package view.umbrella;

import java.awt.Image;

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
	
	private ImageIcon imageIcon = new ImageIcon(this.getClass().getResource(UmbrellaConstants.UMBRELLA_ICON));
	
	// Rappresenta la posizione dell'ombrello ( univoca ) 
	private Position position;

	public UmbrellaButton(int row, int column) {
		super();

		
		// Processo che permette il resize dell'immagine troppo grande
		Image img = this.imageIcon.getImage();
		
		// TODO: trovare dimensione massima
		Image newImage = img.getScaledInstance(120, 120, java.awt.Image.SCALE_SMOOTH);
		this.imageIcon = new ImageIcon(newImage);
		
		this.setIcon(this.imageIcon);
		
		this.position = new Position(row, column);
		
		
	}

	@Override
	public void openBookingPanel() {
		// 
		
	}


}
