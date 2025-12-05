package com.prerna.design_pattern;

public class PassangerPlane implements Plane{

	@Override
	public void takeOff() {
		System.out.println("Passanger Plane is taking off");
		
	}

	@Override
	public void fly() {
		System.out.println("Passanger Plane is flying");
		
	}

	@Override
	public void land() {
		System.out.println("Passanger Plane is landing");
		
	}

}
