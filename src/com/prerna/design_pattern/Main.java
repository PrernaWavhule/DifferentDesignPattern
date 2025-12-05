package com.prerna.design_pattern;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.println("Enter a plane \n1. CargoPlane \n2. PassangerPlane \n3. FighterPlane ");
		Scanner sc = new Scanner(System.in);
		
		String choice = sc.next();
		
		Plane plane = PlaneFactory.getPlane(choice);
		
		plane.takeOff();
		plane.fly();
		plane.land();
	
		sc.close();
	}


}
