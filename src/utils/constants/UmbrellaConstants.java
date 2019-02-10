package utils.constants;

import utils.Pair;

/**
 * 
 * @author Samuele Medici, samuele.medici2@studio.unibo.it ( Mat. 0000718877 )
 *
 */
public final class UmbrellaConstants {
	// Path dell'icona
	public static final String UMBRELLA_ICON = "/umbrella.png";
	
	private final static double smallCost = 10.0;
	private final static double mediumCost = 13.5;
	private final static double largeCost = 17.5;
	
	public enum UmbrellaSize {
		SMALL(new Pair<String, Double>("S", smallCost)),
		MEDIUM(new Pair<String, Double>("M", mediumCost)),
		LARGE(new Pair<String, Double>("L", largeCost));
		
	    private Pair<String, Double> umbrellaSize;
	    UmbrellaSize(Pair<String, Double> umbrellaSize) { this.umbrellaSize = umbrellaSize; }
	    public Pair<String, Double> getValue() { return this.umbrellaSize; }
	}

}
