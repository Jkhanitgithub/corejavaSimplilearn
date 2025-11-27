package io.github.Javedkhan.inheritance;


 class Bicycle {
	 
	 protected int gear;
	 protected int speed;
	 
	 public Bicycle(int startSpeed, int startGear) {
		 gear = startGear;
		 speed = startSpeed;
	 }
	 
	 
	 
	 public void setGear(int newValue) {
		 gear = newValue;
		 
	 }
	 public void applyBrake(int decrement) {
		 speed -= decrement;
	 }
	 public void speedUP(int increment) {
		 speed += increment;
	 }

}
