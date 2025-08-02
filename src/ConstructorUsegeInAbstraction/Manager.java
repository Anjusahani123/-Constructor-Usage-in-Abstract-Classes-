package ConstructorUsegeInAbstraction;

	public class Manager extends Employee {

	    public Manager(int id, String name) {
	        super(id, name); // Calls Employee constructor
	        System.out.println("Manager constructor called");
	    }

	    @Override
	    public String getRole() {
	        return "Manager";
	    }
}
