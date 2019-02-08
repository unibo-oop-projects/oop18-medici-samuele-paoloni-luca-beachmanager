package model;

import java.util.Map;

public interface WorkingSchedule {

	Map<WorkDay, WorkingDay> getWeek();
	
}
