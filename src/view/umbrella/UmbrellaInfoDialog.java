package view.umbrella;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.InputMap;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRootPane;
import javax.swing.KeyStroke;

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
	

	public UmbrellaInfoDialog(JFrame frame, int umbrellaID) {
		super(frame, true);
		
		// Ottenere informazioni in base alla posizione dell'umbrellaID
		
		this.setSize(200,300);
		
		this.umbrellaIDLabel = new JLabel("Posizione: " + String.valueOf(umbrellaID));
		this.add(this.umbrellaIDLabel);
		


		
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
	
	public void setVisibility(boolean isVisibile) {
		this.setVisible(isVisibile);
	}

	protected JRootPane createRootPane() {
	    JRootPane rootPane = new JRootPane();
	    KeyStroke stroke = KeyStroke.getKeyStroke("ESCAPE");

	    
	    InputMap inputMap = rootPane.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
	    inputMap.put(stroke, "ESCAPE");

	    rootPane.getActionMap().put("ESCAPE", new AbstractAction() {
	    	public void actionPerformed(ActionEvent actionEvent) {
	    		setVisibility(false);
	    	}
	    });

	    return rootPane;
	}
	
	
	
	
}
