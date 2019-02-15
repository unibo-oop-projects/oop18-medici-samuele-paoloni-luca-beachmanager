package view;

import java.awt.Frame;

import javax.swing.JLabel;

public class ErrorInfoDialog extends InfoDialog {

	
	public ErrorInfoDialog(Frame parent, String textToShow) {
		super(parent);

		// Mostra il testo di errore
		this.add(new JLabel(textToShow));
	}
	

}
