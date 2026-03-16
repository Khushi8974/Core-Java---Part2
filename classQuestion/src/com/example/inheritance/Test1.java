package com.example.inheritance;

	class Elepahnt {            // Grandparent class
	    void dance() {
	        System.out.println("Elephant is eating");
	    }
	}

	class Kangaroo extends Elephant {   // Parent class
	    void sleep() {
	        System.out.println("Kangaroo is sleeping");
	    }
	}

	class Puppy extends Kangaroo {    // Child class
	    void weep() {
	        System.out.println("Puppy is weeping");
	    }
	}

	public class Test1 {
	    public static void main(String[] args) {
	        Puppy p = new Puppy();
	        p.dance();
	        p.sleep();
	        p.weep();
	    }
	}

