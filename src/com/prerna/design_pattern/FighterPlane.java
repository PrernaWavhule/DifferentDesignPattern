package com.prerna.design_pattern;

public class FighterPlane implements Plane{

	@Override
	public void takeOff() {
		System.out.println("Fighter Plane is taking off");
		
	}

	@Override
	public void fly() {
		System.out.println("Fighter Plane is flying");
		
	}

	@Override
	public void land() {
		System.out.println("Fighter Plane is landing");
		
	}

}
