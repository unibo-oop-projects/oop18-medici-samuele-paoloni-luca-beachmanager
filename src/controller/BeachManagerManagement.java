package controller;
import model.*;
import java.util.*;
public interface BeachManagerManagement {
public Client getUmbrellaInfo(Position pos);
public int getCotNumber(Position pos);
public double rentEquipment(int numUmbrellas, int numSunBench, Client client);
public void giveBack(Position pos);
public void setShift(Employee employee, Shift shift, Date date);
public Pair<Employee, Employee> getShiftInfo(Date date);

}
