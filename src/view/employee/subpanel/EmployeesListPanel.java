package view.employee.subpanel;

import java.awt.GridLayout;
import java.text.SimpleDateFormat;
import java.util.Arrays;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.Employee;

/**
 * Pannello per la visualizzazione della lista dei pannelli
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
 *
 */

public class EmployeesListPanel extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1632303812174558212L;
	// Lista dei dipendenti
	private Employee[] employeesList;

	public EmployeesListPanel(Employee[] employeesList) {
		super();
		this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

		this.employeesList = employeesList;
		this.generatePanelList();
	}

	/**
	 * Genero la lista di pannelli in base alla lista dei dipendenti
	 */
	private void generatePanelList() {
		// Elimino tutto il contenuto precedente
		this.removeAll();
		// Per ogni dipendente aggiungo un pannello con le informazioni
		Arrays.stream(this.employeesList).forEach(employee -> {
			this.add(this.generateEmployeePanelItem(employee));
		});
	}

	private JPanel generateEmployeePanelItem(Employee emp) {
		JPanel empPanel = new JPanel(new GridLayout(0, 2));
		empPanel.add(new JLabel("Nome: " + emp.getName()));
		empPanel.add(new JLabel("Cognome: " + emp.getSurname()));

		// Format date
		SimpleDateFormat format = new SimpleDateFormat("dd/mm/yyyy");
		String finalDate = format.format(emp.getBirthday());
		empPanel.add(new JLabel("Data di nascita: " + finalDate));

		return empPanel;
	}

	public void updateEmployeeList(Employee[] newEmployeeList) {
		this.employeesList = newEmployeeList;
		this.generatePanelList();
	}
}
