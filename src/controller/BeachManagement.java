package controller;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import model.Client;
import model.Employee;
import model.SunBench;
import model.Umbrella;
import utils.Pair;
import utils.Position;
import utils.constants.Shift;

public class BeachManagement implements BeachManagerManagement {

	Map<Map<Umbrella, List<SunBench>>, Client> umbrellaClient;

	Map<Pair<Employee, Employee>, Date> employesPair;

	Map<Map<Shift, Employee>, Date> employesShift;

	public BeachManagement() {
		this.umbrellaClient = new TreeMap<>();
		this.employesShift = new TreeMap<>();
		this.employesPair = new TreeMap<>();
	}

	public Map<Map<Umbrella, List<SunBench>>, Client> getMapUmbCl() {
		return this.umbrellaClient;
	}

	public Map<Pair<Employee, Employee>, Date> getMapShiftEmp() {
		return this.employesPair;
	}

	public Map<Map<Shift, Employee>, Date> getMapTurnoDipendente() {
		return this.employesShift;
	}

	@Override
	public Client getUmbrellaInfo(Position pos) {
		Client client = null;// TODO Auto-generated method stub
		for (Map<Umbrella, List<SunBench>> map : umbrellaClient.keySet()) {
			for (Umbrella umb : map.keySet()) {
				if (umb.getPosition().equals(pos)) {
					// List<SunBench> list=map.get(umb);
					client = this.umbrellaClient.get(map);
					// return client;
				}
			}
		}
		return client;
	}

	@Override
	public int getCotNumber(Position pos) {
		for (Map<Umbrella, List<SunBench>> map : umbrellaClient.keySet()) {
			for (Umbrella umb : map.keySet()) {
				if (umb.getPosition().equals(pos)) {
					return map.get(umb).size();
				}
			}
		}
		return 0;
	}

	@Override
	public double rentEquipment(int numUmbrellas, int numSunBench, Client client) {
           
            int numBenchRemaining=numSunBench;
            double total=0.0;
            int umbrellaFree=0;
            for(int i=0;i<numUmbrellas;i++){ 
             for(Map<Umbrella,List<SunBench>> map :umbrellaClient.keySet()){
               for(Umbrella umb: map.keySet()){
                    if(!umb.isAlreadyOccupied()){
                        umbrellaFree++;
                 }
               }
             }
            if(umbrellaFree==0){
                return 0.0;
            }else{
            for(Map<Umbrella,List<SunBench>> map :umbrellaClient.keySet()){
               for(Umbrella umb: map.keySet()){
                    if(!umb.isAlreadyOccupied()){
                       umb.rent();   
                        total+=umb.getCost();  
                        if(numBenchRemaining>=4){
                            for(int j=0;j<=4;j++){
                              SunBench sunBench=new SunBench(umb.getPosition());
                                map.get(umb).add(sunBench);
                                total+=sunBench.getCost();
                                numBenchRemaining--;
                            }     
                        }else{ 
                            for(int k=0;k<=numBenchRemaining;k++){
                              SunBench sunBench=new SunBench(umb.getPosition());
                                map.get(umb).add(sunBench);
                                total+=sunBench.getCost();
                            }
                            numBenchRemaining=0;
                        }
                          this.map.put(map, client);
                          
                    }
               }
            }
            }
            }
            return total;
        }
	
	@Override
	public void giveBack(Position pos) {
		// TODO Auto-generated method stub
		for (Map<Umbrella, List<SunBench>> map : umbrellaClient.keySet()) {
			for (Umbrella umb : map.keySet()) {

				if (umb.getPosition().equals(pos)) {
					umb.giveBack();
					Iterator<SunBench> it = map.get(umb).iterator();
					while (it.hasNext()) {
						map.get(umb).remove(it.next());
					}

				}
			}
		}
	}

	public void setShift(Employee employee, Shift shift, Date date) {
		Map<Shift, Employee> map = new TreeMap();
		map.put(shift, employee);
		this.employesShift.put(map, date);
	}

	@Override
	public Pair<Employee, Employee> getShiftInfo(Date date) {
		// TODO Auto-generated method stub
		for (Pair<Employee, Employee> pair : employesPair.keySet()) {
			if (employesPair.get(pair).equals(date)) {
				return pair;
			}
		}
		return null;
	}

	@Override
	public boolean isUmbrellaAlreadyRent(Position pos) {
	 for(Map<Umbrella,List<SunBench>> map :map.keySet()){
               for(Umbrella umb: map.keySet()){
			   		if(umb.getPosition.equals(pos)){
					
                    if(!umb.isAlreadyOccupied()){
					return false;
					}else{
					return true;
					}
					}
	}

}
