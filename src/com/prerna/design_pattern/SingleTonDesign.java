package com.prerna.design_pattern;

class Demo{
	
	public static Demo INSATANCE = null;
	
	private Demo() {
		// TODO Auto-generated constructor stub
	}
	
	synchronized public static Demo getInstance() {
		
		if(INSATANCE == null) {
			return INSATANCE = new Demo();
		}
		
		return INSATANCE;
	}
	
}

public class SingleTonDesign {

	public static void main(String[] args) {
		Demo d1 = Demo.getInstance();
		Demo d2 = Demo.getInstance();
		Demo d3 = Demo.getInstance();
		
		System.out.println(d1);
		System.out.println(d2);
		System.out.println(d3);

	}

}
