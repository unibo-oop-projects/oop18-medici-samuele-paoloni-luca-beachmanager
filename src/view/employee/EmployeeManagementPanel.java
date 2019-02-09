package view.employee;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

import controller.UserFactoryImpl;
import model.Employee;
import view.employee.subpanel.AddEmployeePanel;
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
	
	// Pannello che contiene il layout per lo switch dei pannelli
	JPanel cardPanel = new JPanel(this.cardLayout);
	
	// Pannelli per la gestione
	private EmployeesListPanel listPanel; // Lista dei dipendenti
	private final String listPanelID = "listPanel";
	
	private AddEmployeePanel addEmpPanel; // Lista dei dipendenti
	private final String addEmpPanelID = "AddEmployeePanel";

	public EmployeeManagementPanel() {
		super(new GridLayout(0, 2));
		// Ottenere tutta la lista degli employee
		this.employeeList = this.userFactorImpl.getAllEmployes();
		
		this.listPanel = new EmployeesListPanel(this.employeeList);
		this.addEmpPanel = new AddEmployeePanel();
		
		cardPanel.add(this.listPanelID, this.listPanel);
		cardPanel.add(this.addEmpPanelID, this.addEmpPanel);
		
		
		//Pannello di destra che conterrà i bottoni per lo switch dei pannelli
		JPanel buttonPanel = new JPanel();
		
		JButton listButton = new JButton("Lista dipendenti");
		listButton.addActionListener(e -> {
			this.showListPanel();
		});
		buttonPanel.add(listButton);
		
		JButton addButton = new JButton("Aggiungi dipendente");
		addButton.addActionListener(e -> {
			this.showAddEmployeePanel();
		});
		
		buttonPanel.add(addButton);
		
		cardPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		this.add(cardPanel);
		
		buttonPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		this.add(buttonPanel);

	}

	// Metodi per visualizzare i pannelli all'interno del CardLayout
	
	/**
	 * Mostra pannello per la lista dei dipendenti
	 */
	private void showListPanel() {
		if (!this.listPanel.isVisible()) {
			this.cardLayout.show(this.cardPanel, this.listPanelID);
		}
	}
	
	/**
	 * Mostra il pannello per l'aggiunta dei dipendenti
	 */
	private void showAddEmployeePanel() {
		if (!this.addEmpPanel.isVisible()) {
			this.cardLayout.show(this.cardPanel, this.addEmpPanelID);
		}
	}
}
