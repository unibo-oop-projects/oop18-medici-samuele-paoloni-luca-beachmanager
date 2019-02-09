package model;

import java.util.Date;

public interface Document extends Cloneable{

	String getName();
	
	String getValue();
	
	Date getExpireDate();
	
}
