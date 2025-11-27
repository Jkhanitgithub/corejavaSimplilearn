package io.github.Javedkhan.classes;

public class Cuboid {
	int width;
	int height;
	int depth;
	
	Cuboid(int width, int height, int depth) {
		this.width = width;
		this.height = height;
		this.depth = depth;
	}
	
	Cuboid(int dimension) {
	    width = dimension;
		height = dimension;
		depth = dimension;
	}
	
	Cuboid(int i, int j) {
		this.width = 10;
		this.height = 10;
		this.depth = 10;
		
	}
	
	public Cuboid() {
		// TODO Auto-generated constructor stub
	}

	int volume() {
		return width  * height  * depth;
		
	}
	
	public static void main(String args[]) {
		int volume;
		
		Cuboid stdCuboid = new Cuboid(10, 20, 15);
		volume = stdCuboid.volume();
		System.out.println(" volume of a simple cuboid is: " + volume);
		
		Cuboid cuboidwithDefaults = new Cuboid(10, 20);
		volume = cuboidwithDefaults.volume();
		System.out.println("volume of cuboid with default depth is: " +volume);
		
		Cuboid cube = new Cuboid(10);
		volume = cube.volume();
		System.out.println("volume of defaultCuboid is: " +volume);
		
		Cuboid defaultCuboid = new Cuboid();
		volume = defaultCuboid.volume();
		System.out.println("volume of defaultCuboid is: " + volume);
		
		
	}

}
