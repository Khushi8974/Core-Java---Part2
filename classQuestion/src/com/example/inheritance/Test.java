package com.example.inheritance;

	class Animal {          // Parent class
	    void eat() {
	        System.out.println("Animal is eating");
	    }
	}

	class Dog extends Animal {    // Child class
	    void bark() {
	        System.out.println("Dog is barking");
	    }
	}
	public class Test {
	    public static void main(String[] args) {
	        Dog d = new Dog();
	        d.eat();   // method from parent class
	        d.bark();  // method from child class
	    }
	}

