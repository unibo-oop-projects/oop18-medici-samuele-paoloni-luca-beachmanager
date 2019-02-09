package controller;

import java.util.Date;
import java.util.Deque;
import java.util.LinkedList;

import model.Client;
import model.ClientImpl;
import model.Employee;
import model.Person;
import model.SimpleUser;

public class UserFactoryImpl implements UserFactory {

	private Deque<SimpleUser> simpleUsers;
	private Deque<Client> clients;
	private Deque<Employee> employee;
	
	public UserFactoryImpl() {
		this.simpleUsers = new LinkedList<>();
		this.clients = new LinkedList<>();
		this.employee = new LinkedList<>();
	}
	
	@Override
	public Person getSimpleUser(String name, String lastName, Date birthDate) {
		this.simpleUsers.addLast(new SimpleUser(name, lastName, birthDate));
		return this.simpleUsers.getLast();
	}

	@Override
	public Client getClient(String name, String lastName, Date birthDate, String id, Date registrationDate) {
		this.clients.addLast(new ClientImpl(name, lastName, birthDate, id, registrationDate));
		return this.clients.getLast();
	}

	@Override
	public Employee getEmployee(String name, String lastName, Date birthDate) {
		// this.employee.addLast(new EmployeeImpl(name, lastName, birthDate));
		return this.employee.getLast();
	}

	@Override
	public Deque<SimpleUser> getAllSimpleUser() {
		return new LinkedList<SimpleUser>(this.simpleUsers);
	}

	@Override
	public Client[] getAllClients() {
		return this.clients.toArray(new Client[this.clients.size()]);
	}

	@Override
	public Employee[] getAllEmployes() {
		return this.employee.toArray(new Employee[this.employee.size()]);
	}

	@Override
	public void removeSimpleUser(SimpleUser person) {
		if(this.simpleUsers.contains(person)) {
			this.simpleUsers.remove(person);
		}
	}

	@Override
	public void removeClient(Client client) {
		if(this.clients.contains(client)) {
			this.clients.remove(client);
		}
	}

	@Override
	public void removeEmployee(Employee employee) {
		if(this.employee.contains(employee)) {
			this.employee.remove(employee);
		}
	}

}
