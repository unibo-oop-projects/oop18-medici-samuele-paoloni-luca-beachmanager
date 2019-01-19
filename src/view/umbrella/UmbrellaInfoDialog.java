package view.umbrella;

import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;

import utils.constants.UmbrellaConstants;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
 *
 */

public class UmbrellaInfoDialog extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7657943773272051506L;
	// Numero identificativo dell'ombrello
	private JLabel umbrellaIDLabel;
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
	

	public UmbrellaInfoDialog(int umbrellaID) {
		super();
		
		this.comboBox = new JComboBox<>();
		
		this.comboBox.addItem(largeLabel);
		this.comboBox.addItem(mediumLabel);
		this.comboBox.addItem(smallLabel);
		
		this.umbrellaIDLabel = new JLabel(String.valueOf(umbrellaID));
		
		// Operazioni per ottenere le informazioni su cliente posizioni etc
			
		
		this.add(this.umbrellaIDLabel);
		this.add(this.clientLabel);
		this.add(this.positionLabel);
		this.add(this.sizeLabel);
		
	}
	
	
	
	
}
