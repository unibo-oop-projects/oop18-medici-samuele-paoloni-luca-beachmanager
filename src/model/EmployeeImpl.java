package model;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class EmployeeImpl extends SimpleUser implements EmployeeInterface {

	private SortedMap<Date, WorkingSchedule> wShedule = new TreeMap<>();
		
	public EmployeeImpl(final String name,final String lastName,final Date birthDate) {
		super(name, lastName, birthDate);
	}

	@Override
	public Map<Date, WorkingSchedule> getWorkingSchedule() {
		return new HashMap<>(this.wShedule);
	}

	@Override
	public void addWorkingSchedule(final Date date, final WorkingSchedule workingSchedule) {
		this.wShedule.put(date, workingSchedule);
	}

	@Override
	public void removeWorkingSchedule(Date date) {
		if(this.wShedule.containsKey(date)) {
			this.wShedule.remove(date);
		}
	}
	
}
