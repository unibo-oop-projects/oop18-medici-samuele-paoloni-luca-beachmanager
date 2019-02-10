package view;

import java.awt.Frame;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JRootPane;
import javax.swing.KeyStroke;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it (Mat. 0000718877 )
 *
 */
public class InfoDialog extends JDialog {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5158382337213871668L;

	public InfoDialog(Frame parent) {
		super(parent, true);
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
