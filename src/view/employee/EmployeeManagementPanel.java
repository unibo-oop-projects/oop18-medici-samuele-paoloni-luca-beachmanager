package view.employee;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JPanel;

import model.Employee;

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
	
	private Employee[] employeeList; 

	public EmployeeManagementPanel() {
		super();
		
		this.setLayout(new FlowLayout());
		this.setBackground(Color.CYAN);
		
		// Ottenere tutta la lista degli employee
		
		this.employeeList = new Employee[3];
		
		for (int i = 0; i < this.employeeList.length; i++) {
			EmployeeButton eButton = new EmployeeButton();
			this.add(eButton);
		}
		
	}
	
	/**
	 * Set this JPanel to visibile
	 */
	public void setVisibility(boolean visibility) {
		this.setVisibility(visibility);
	}

}
