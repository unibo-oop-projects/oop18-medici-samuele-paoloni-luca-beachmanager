package view.umbrella;

import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;

import view.umbrella.UmbrellaConstants;

public class UmbrellaInfoDialog extends JDialog {

	// Numero identificativo dell'ombrello
	private JLabel umbrellaIDLabel;
	// nome cliente 
	private JLabel client;
	// Posizione dell'ombrello
	private JLabel position;
	// Dimensione
	private JLabel size;
	
	private JLabel large = new JLabel(UmbrellaConstants.LARGE);
	private JLabel medium = new JLabel(UmbrellaConstants.MEDIUM);
	private JLabel small = new JLabel(UmbrellaConstants.SMALL);
	
	private JComboBox<JLabel> comboBox = new JComboBox<>();

	public UmbrellaInfoDialog(int umbrellaID) {
		super();
		
		this.umbrellaIDLabel = new JLabel(String.valueOf(umbrellaID));
		
		// Operazioni per ottenere le informazioni su cliente posizioni etc
		
		this.add(umbrellaIDLabel);
		
	}
	
	
	
	
}
