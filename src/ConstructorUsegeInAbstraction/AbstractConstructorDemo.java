package ConstructorUsegeInAbstraction;

public class AbstractConstructorDemo {
	    public static void main(String[] args) {
	        Employee e1 = new Manager(101, "Alice");
	        e1.displayInfo();

	        System.out.println();

	        Employee e2 = new Developer(102, "Bob");
	        e2.displayInfo();
	    }
}

