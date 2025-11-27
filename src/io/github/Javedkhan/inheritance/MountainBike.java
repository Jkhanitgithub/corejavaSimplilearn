package io.github.Javedkhan.inheritance;

 class MountainBike extends Bicycle {
	 
	 public int seatHeight;
	 
	 public MountainBike(int starHeight,
			             int starSpeed,
			             int startGear) {
		 super(starSpeed, startGear);
		 seatHeight = starHeight;
		 
	 }
	 
	 public void setHeight(int newValue) {
		 gear = newValue;
	 }
	 
	 public void applyBrake(int decrement) {
		 speed -= decrement;
	 }
	 
	 public void speedUp(int increment) {
		 speed += increment;
	 }
	 

}
