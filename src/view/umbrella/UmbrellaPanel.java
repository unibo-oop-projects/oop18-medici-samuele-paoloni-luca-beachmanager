package view.umbrella;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JPanel;

public class UmbrellaPanel extends JPanel {
	
	/**
	 * Rappresentano i numeri di file e di colonne del pannello
	 */
	private static final int ROWS = 6; 
	private static final int COLUMNS = 8;

	public UmbrellaPanel() {
		super();
		
		this.setLayout(new GridLayout(UmbrellaPanel.ROWS, UmbrellaPanel.COLUMNS));
		this.setBackground(Color.YELLOW);
		
		for (int i = 0; i < UmbrellaPanel.ROWS; i++) {
			for (int j = 0; j < UmbrellaPanel.COLUMNS; j++) {
				
				UmbrellaButton btn = new UmbrellaButton(i, j);
				
				this.add(btn);
			}
		}
	}

}
