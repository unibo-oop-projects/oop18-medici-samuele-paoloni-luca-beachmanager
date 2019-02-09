package view.employee.subpanel;

import java.awt.GridLayout;
import java.text.SimpleDateFormat;

import javax.swing.JLabel;
import javax.swing.JPanel;

import model.Employee;

/**
* Pannello per la visualizzazione della lista dei pannelli
* @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
*
*/

public class EmployeesListPanel extends JPanel {

	// Lista dei dipendenti
	private Employee[] employeesList;
	
	public EmployeesListPanel(Employee[] employeesList) {
		super(new GridLayout(0,1));
		
		this.employeesList = employeesList;
		// Per ogni dipendente aggiungo un pannello con le informazioni
		for (int i = 0; i < this.employeesList.length; i++) {
			this.add(this.generateEmployeePanelItem(this.employeesList[i]));
		}
	}
	

	private JPanel generateEmployeePanelItem(Employee emp) {
		JPanel empPanel = new JPanel(new GridLayout(0, 2));
		empPanel.add(new JLabel("Nome: " + emp.getName()));
		empPanel.add(new JLabel("Cognome: "+ emp.getSurname()));
		
		//Format date
		SimpleDateFormat format = new SimpleDateFormat("dd/mm/yyyy");
		String finalDate = format.format(emp.getBirthday());
		empPanel.add(new JLabel("Data di nascita: " + finalDate));
		
		return empPanel;
	}
}
