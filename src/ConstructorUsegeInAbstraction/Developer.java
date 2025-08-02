package ConstructorUsegeInAbstraction;

public class Developer extends Employee {

	    public Developer(int id, String name) {
	        super(id, name); // Calls Employee constructor
	        System.out.println("Developer constructor called");
	    }

	    @Override
	    public String getRole() {
	        return "Developer";
	    }
}

