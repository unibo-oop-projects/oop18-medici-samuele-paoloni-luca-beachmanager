package view.umbrella;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;

import utils.Position;
import utils.constants.UmbrellaConstants;
import view.InfoDialog;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
 *
 */

public class UmbrellaInfoDialog extends InfoDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7657943773272051506L;
	
	// Numero identificativo dell'ombrello
	private JLabel umbrellaIDLabel;
	
	// Flag se l'ombrellone è occupato
	private JLabel isOccupied;
	
	// nome cliente 
	private JLabel clientLabel;
	
	// Posizione dell'ombrello
	private JLabel positionLabel;

	// Dimensione
	private JLabel sizeLabel;
	
	private final JLabel largeLabel = new JLabel(UmbrellaConstants.LARGE);
	private final JLabel mediumLabel = new JLabel(UmbrellaConstants.MEDIUM);
	private final JLabel smallLabel = new JLabel(UmbrellaConstants.SMALL);
	
	private JComboBox<JLabel> comboBox;
	

	public UmbrellaInfoDialog(JFrame frame, Position position) {
		super(frame);
		
		// Ottenere informazioni in base alla posizione dell'umbrellaID
		
		this.setSize(200,300);
		
		this.umbrellaIDLabel = new JLabel("Fila: " + (position.getRow() + 1) + " Numero: " + position.getNumber());
		this.add(this.umbrellaIDLabel);

		
		// AGGIUNGERE CONTROLLER PER OTTENERE INFORMAZIONI
		
		
		/*
		this.comboBox = new JComboBox<>();
		
		this.comboBox.addItem(largeLabel);
		this.comboBox.addItem(mediumLabel);
		this.comboBox.addItem(smallLabel);
		

		
		// Operazioni per ottenere le informazioni su cliente posizioni etc
        
        
		this.add(this.clientLabel);
		this.add(this.positionLabel);
		this.add(this.sizeLabel);
		*/
	}
}
