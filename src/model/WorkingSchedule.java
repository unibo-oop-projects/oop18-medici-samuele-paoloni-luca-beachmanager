package controller;

import java.util.Map;

import model.WorkDay;
import model.WorkingDay;

public interface WorkingSchedule {

	Map<WorkDay, WorkingDay> getWeek();
	
}
