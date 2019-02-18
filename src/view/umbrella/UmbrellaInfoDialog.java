package view.umbrella;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import controller.BeachManagerManagement;
import utils.Position;
import view.InfoDialog;

/**
 * Dialog che mostra le informazioni legate all'ombrello
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
 *
 */

public class UmbrellaInfoDialog extends InfoDialog {


	private static final long serialVersionUID = -7657943773272051506L;

	// Label clienti
	private JLabel clientLabel;
	private JLabel sunbenchLabel;

	public UmbrellaInfoDialog(JFrame frame, Position position, BeachManagerManagement booking) {
		super(frame);
		
		this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		
		this.add(new JLabel("Fila: " + (position.getRow() + 1)));
		this.add(new JLabel("Numero della fila: " + position.getNumber()));
			
		// Se l'ombrello è stato prenotato fornisco le informazioni del cliente
		if (booking.isUmbrellaAlreadyRent(position)) {
			this.clientLabel = new JLabel("Cliente: " + booking.getUmbrellaInfo(position));
			this.sunbenchLabel = new JLabel("Numero stendini: " + booking.getCotNumber(position));
			
			this.add(this.clientLabel);
			this.add(sunbenchLabel);
			
			JButton giveBackButton = new JButton("Restituisci");
			
			giveBackButton.addActionListener(e -> {
				booking.giveBack(position);
			});

			this.add(giveBackButton);
		}
	}
	
	
}
