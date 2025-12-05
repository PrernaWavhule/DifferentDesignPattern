package com.prerna.design_pattern;

public class CargoPlane implements Plane{

	@Override
	public void takeOff() {
		System.out.println("Cargo Plane is taking off");
		
	}

	@Override
	public void fly() {
		System.out.println("Cargo Plane is flying");
		
	}

	@Override
	public void land() {
		System.out.println("Cargo Plane is landing");
		
	}

}
