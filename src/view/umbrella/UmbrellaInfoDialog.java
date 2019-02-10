package view.umbrella;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;

import utils.Position;
import utils.constants.UmbrellaConstants;
import view.InfoDialog;

/**
 * Dialog che mostra le informazioni legate all'ombrello
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
 *
 */

public class UmbrellaInfoDialog extends InfoDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7657943773272051506L;

	private Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
	

	// Flag se l'ombrellone è occupato
	private JLabel isOccupied;

	// nome cliente
	private JLabel clientLabel;

	// Posizione dell'ombrello
	private JLabel positionLabel;



	private JComboBox<JLabel> comboBox;

	public UmbrellaInfoDialog(JFrame frame, Position position) {
		super(frame);

		// Ottenere informazioni in base alla posizione dell'umbrellaID

		int width = 400;
		int height = 400;
	
		this.setSize(width, height);
		this.setLocation(dimension.width / 2 - width / 2, dimension.height / 2 - height / 2);

		this.positionLabel = new JLabel("Fila: " + (position.getRow() + 1) + " Numero: " + position.getNumber());
		this.add(this.positionLabel);

		// AGGIUNGERE CONTROLLER PER OTTENERE INFORMAZIONI
	}
}
