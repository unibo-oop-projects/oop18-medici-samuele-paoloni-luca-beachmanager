package view.employee;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

import controller.UserFactoryImpl;
import model.Employee;
import view.employee.subpanel.EmployeesListPanel;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
 *
 */

public class EmployeeManagementPanel extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4247759100643770011L;

	// Controller per i dipendenti

	private UserFactoryImpl userFactorImpl = new UserFactoryImpl();

	// Lista dei dipendenti
	private Employee[] employeeList;
	
	//Card layout utilizzato per lo switch
	private CardLayout cardLayout = new CardLayout();
	
	// Pannelli per la gestione
	private EmployeesListPanel listPanel; // Lista dei dipendenti
	private final String listPanelID = "listPanel";

	public EmployeeManagementPanel() {
		super(new GridLayout(0, 2));
		// Ottenere tutta la lista degli employee
		this.employeeList = this.userFactorImpl.getAllEmployes();
		
		this.listPanel = new EmployeesListPanel(this.employeeList);
		
		// Pannello di sinistra che conterrà i pannelli per lo scambio
		JPanel cardPanel = new JPanel(this.cardLayout);
		cardPanel.add(this.listPanelID, this.listPanel);
		
		
		//Pannello di destra che conterrà i bottoni per lo switch dei pannelli
		JPanel buttonPanel = new JPanel();
		
		JButton listButton = new JButton("Lista dipendenti");
		buttonPanel.add(listButton);
		
		cardPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		this.add(cardPanel);
		
		buttonPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		this.add(buttonPanel);

	}

}
