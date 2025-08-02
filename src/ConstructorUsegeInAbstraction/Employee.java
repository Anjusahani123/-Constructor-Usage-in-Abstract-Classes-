package ConstructorUsegeInAbstraction;

public abstract class Employee
{
	    protected int id;
	    protected String name;

	    // Abstract class constructor
	    public Employee(int id, String name) {
	        this.id = id;
	        this.name = name;
	        System.out.println("Employee constructor called");
	    }

	    // Abstract method to be implemented by subclasses
	    public abstract String getRole();

	    public void displayInfo() {
	        System.out.println("ID: " + id + ", Name: " + name + ", Role: " + getRole());
	    }
}

