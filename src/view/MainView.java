package view;

import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Toolkit;

import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JPanel;

import view.employee.EmployeeManagementPanel;
import view.menus.SideMenu;
import view.umbrella.UmbrellaPanel;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
 *
 *
 */

public class MainView {
	
	
	// Data che rappresenta il giorno corrente
	// private Date date = new Date(System.currentTimeMillis());

	//private JLabel label =  new JLabel("Today: " + date.getTime());
	
	private Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
	
	private final int width = dimension.width * 2 / 3;
	private final int height = dimension.width / 2;
	
	// Pannelli
	UmbrellaPanel umbrellaPanel;
	EmployeeManagementPanel emPanel;
	
	// JFrame principale
	
	JFrame mainFrame = new JFrame("Beach Manager");
	
	JMenuBar menuBar = new JMenuBar();
	
	public MainView() {
		// Pannello principale
		JPanel mainPanel = new JPanel();

		// Pannello menù 
		
		// JPanel menuPanel = new JPanel();
		
		
		mainPanel.setLayout(new GridBagLayout());
		
		this.umbrellaPanel = new UmbrellaPanel(this.width, this.height);
		this.emPanel = new EmployeeManagementPanel();
		this.emPanel.setVisible(false);
		
		// Utilizzo GridBagConstrainst per centrare il pannello
		mainPanel.add(this.umbrellaPanel, new GridBagConstraints());
		mainPanel.add(this.emPanel, new GridBagConstraints());
		
		// Barra del menù
		SideMenu sideMenu = new SideMenu(this);
		
		this.menuBar.add(sideMenu);
		
		this.mainFrame.setJMenuBar(this.menuBar);

		// Aggiungo il pannello principale al frame setto le dimensioni
		this.mainFrame.getContentPane().add(mainPanel);
		this.mainFrame.setLayout(new CardLayout());
		this.mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.mainFrame.setSize(width, height);

		// Centro il mainFrame con le dimensioni appena settate
		this.mainFrame.setLocation(dimension.width / 2 - this.mainFrame.getSize().width / 2, 
				dimension.height / 2 - this.mainFrame.getSize().height / 2 );
		
	}
	/**
	 * Metodo che rende visibile il frame
	 */
	public void show() {
		this.mainFrame.setVisible(true);
	}
	
	// Metodi per cambiare il pannello visualizzato
	
	public void showUmbrellaPanel() {
		
	}

}
