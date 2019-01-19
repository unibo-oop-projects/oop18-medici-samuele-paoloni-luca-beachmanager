package view.menus;
import javax.swing.*;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
 *
 */

public class SideMenu extends JMenu {
	

	private static final long serialVersionUID = 1L;
	
	private static final String BOOKING = "Booking";
	private static final String WORK_DAY = "Work Day";
	private static final String MANAGE_EMPLOYEE = "Management Employee";
	private static final String PAYMENT = "Payment";
	
	/**
	 * Construttore per la classe SideMenu
	 */
	public SideMenu() {
		// Aggiungo una barra al menù
		super();
		this.add(new JMenuBar());

		// aggiungo gli item che servono alla barra
		JMenuItem booking = new JMenuItem(BOOKING);
		JMenuItem workDay = new JMenuItem(WORK_DAY);
		JMenuItem manageEmployee = new JMenuItem(MANAGE_EMPLOYEE);
		JMenuItem payment = new JMenuItem(PAYMENT);
		
		this.add(booking);
		this.add(workDay);
		this.add(manageEmployee);
		this.add(payment);
		
	}

}
