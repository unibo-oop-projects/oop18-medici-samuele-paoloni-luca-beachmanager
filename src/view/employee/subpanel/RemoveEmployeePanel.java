package view.employee.subpanel;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;

import model.Employee;

/**
 * Pannello per rimuovere un dipendente dal sistema
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it (Mat. 0000718877 )
 *
 */
public class RemoveEmployeePanel extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6237891517623637374L;
	
	// ComboBox per la lista dei dipendenti
	private JComboBox<String> employeeComboBox = new JComboBox<String>();

	public RemoveEmployeePanel(Employee[] employeeList) {
		super();

		// Aggiungo tutti i dipendenti alla comboBox
		for (int i = 0; i < employeeList.length; i++) {
			this.employeeComboBox.addItem(employeeList[i].getFullName());
		}

		// Il primo dell'elemento della lista è selezionato
		if (employeeList.length != 0 ) {
			this.employeeComboBox.setSelectedIndex(0);
		}

		JButton fireEmployee = new JButton("Licenzia");
		fireEmployee.addActionListener(e -> {
			System.out.println((String)this.employeeComboBox.getSelectedItem());
		});

		this.add(this.employeeComboBox);
		this.add(fireEmployee);
	}
}
