package view.employee;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

import controller.UserFactoryImpl;
import model.Employee;
import view.employee.subpanel.AddEmployeePanel;
import view.employee.subpanel.EmployeesListPanel;
import view.employee.subpanel.RemoveEmployeePanel;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
 *
 */

public class EmployeeManagementPanel extends JPanel implements EmployeeManagementInterface {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4247759100643770011L;

	// Controller per i dipendenti

	private UserFactoryImpl userFactorImpl = new UserFactoryImpl(this);

	// Lista dei dipendenti
	private Employee[] employeeList;

	// Card layout utilizzato per lo switch
	private CardLayout cardLayout = new CardLayout();

	// Pannello che contiene il layout per lo switch dei pannelli
	JPanel cardPanel = new JPanel(this.cardLayout);

	// Pannelli per la gestione
	private EmployeesListPanel listPanel; // Pannello lista dei dipendenti
	private final String listPanelID = "listPanel";

	private AddEmployeePanel addEmpPanel; // Pannello Aggiunta dei dipendenti
	private final String addEmpPanelID = "AddEmployeePanel";

	private RemoveEmployeePanel removeEmpPanel;
	private final String removeEmpPanelID = "RemoveEmployeePanel";

	public EmployeeManagementPanel() {
		super(new GridLayout(0, 2));
		// Ottenere tutta la lista degli employee
		this.employeeList = this.userFactorImpl.getAllEmployes();

		this.listPanel = new EmployeesListPanel(this.employeeList);
		this.removeEmpPanel = new RemoveEmployeePanel(this.employeeList, this.userFactorImpl);
		this.addEmpPanel = new AddEmployeePanel(this.userFactorImpl);

		JPanel buttonPanel = this.buildButtonPanel();

		cardPanel.add(this.listPanelID, this.listPanel);
		cardPanel.add(this.addEmpPanelID, this.addEmpPanel);
		cardPanel.add(this.removeEmpPanelID, this.removeEmpPanel);

		cardPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		this.add(cardPanel);

		buttonPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		this.add(buttonPanel);

	}

	/**
	 * Costruisce il pannello per i bottoni utilizzati per lo switch dei pannelli
	 * 
	 * @return Pannello dei bottoni
	 */
	private JPanel buildButtonPanel() {
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

		// Bottone pannello lista
		JButton listButton = new JButton("Lista dipendenti");
		listButton.addActionListener(e -> {
			this.showListPanel();
		});

		// Bottone pannello aggiunta
		JButton addButton = new JButton("Aggiungi dipendente");
		addButton.addActionListener(e -> {
			this.showAddEmployeePanel();
		});

		// Bottone pannello licenziamento
		JButton removeButton = new JButton("Licenzia dipendente");
		removeButton.addActionListener(e -> {
			this.showRemoveEmployeePanel();
		});

		// Centro i bottoni sull'asse X
		listButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		addButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		removeButton.setAlignmentX(Component.CENTER_ALIGNMENT);

		buttonPanel.add(listButton);
		buttonPanel.add(addButton);
		buttonPanel.add(removeButton);

		return buttonPanel;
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

	/**
	 * Mostra il pannello per l'aggiunta dei dipendenti
	 */
	private void showRemoveEmployeePanel() {
		if (!this.removeEmpPanel.isVisible()) {
			this.cardLayout.show(this.cardPanel, this.removeEmpPanelID);
		}
	}

	@Override
	public void updateEmployeeList(Employee[] employeeList) {
		// aggiorno tutti i sottopannelli
		this.listPanel.updateEmployeeList(employeeList);
		this.removeEmpPanel.updateEmployeeList(employeeList);
	}
}
