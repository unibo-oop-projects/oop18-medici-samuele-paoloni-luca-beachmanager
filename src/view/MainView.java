package view;

import javax.swing.*;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.*;

public class MainView {
	
	
	// Data che rappresenta il giorno corrente
	Date date = new Date(System.currentTimeMillis());
	JLabel label =  new JLabel("Today: " + date.getTime());
	
	Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
	
	// JFrame principale
	
	JFrame mainFrame = new JFrame("Beach Manager");
	
	public MainView() {
		// Pannello principale
		JPanel mainPanel = new JPanel();
		
		
		// Aggiungo il pannello principale al frame setto le dimensioni
		this.mainFrame.getContentPane().add(mainPanel);
		this.mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.mainFrame.setSize(600, 400);
		this.mainFrame.setLocation(dimension.width / 2 - this.mainFrame.getSize().width / 2, 
				dimension.height / 2 - this.mainFrame.getSize().height / 2 );

		
		// Rendo visibile il frame
		this.mainFrame.setVisible(true);
		
	}

}
