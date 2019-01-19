package view;

import javax.swing.*;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.*;

import view.SideMenu;

public class MainView {
	
	
	// Data che rappresenta il giorno corrente
	Date date = new Date(System.currentTimeMillis());
	JLabel label =  new JLabel("Today: " + date.getTime());
	
	Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
	
	int width = dimension.width * 2 / 3;
	int height = dimension.width / 2;
	
	// JFrame principale
	
	JFrame mainFrame = new JFrame("Beach Manager");
	
	public MainView() {
		// Pannello principale
		JPanel mainPanel = new JPanel();

		// Pannello menù 
		JPanel menuPanel = new JPanel();
		
		// Menu laterale
		SideMenu sideMenu = new SideMenu();
		
		menuPanel.add(sideMenu);
		menuPanel.setBounds(30, 30, 50, 50);
		
		mainPanel.add(menuPanel);

		// Aggiungo il pannello principale al frame setto le dimensioni
		this.mainFrame.getContentPane().add(mainPanel);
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

}
