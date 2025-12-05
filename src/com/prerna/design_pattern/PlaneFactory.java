package com.prerna.design_pattern;

public class PlaneFactory {
	
	static Plane getPlane(String choice){
		
		if(choice.equalsIgnoreCase("CargoPlane")) {
			return new CargoPlane();
		}else if(choice.equalsIgnoreCase("PassangerPlane")) {
			return new PassangerPlane();
		}else if(choice.equalsIgnoreCase("FighterPlane")) {
			return new FighterPlane();
		}
		
		return null;
	}

}
