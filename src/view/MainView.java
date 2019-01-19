package view;

import javax.swing.*;
import java.util.*;

public class MainView {
	
	
	// Data che rappresenta il giorno corrente
	Date date = new Date(System.currentTimeMillis());
	JLabel label =  new JLabel("Today: " + date.getTime());
	
	// JFrame principale
	
	JFrame mainFrame = new JFrame("Beach Manager");
	
	public MainView() {
		// Pannello principale
		JPanel mainPanel = new JPanel();
		
		// Aggiungo il pannello principale al frame setto le dimensioni
		this.mainFrame.getContentPane().add(mainPanel);
		this.mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.mainFrame.setSize(300, 200);
		
		// Rendo visibile il frame
		this.mainFrame.setVisible(true);
		
	}

}
