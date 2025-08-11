package carRental;

public abstract class Car {
	 private int CarID;
	    private boolean Avaliable;
	    protected double price;
	    private int HorsePower;

	    public Car(int CarID, double price, int HorsePower) {
	        this.CarID = CarID;
	        this.price = price;
	        this.HorsePower = HorsePower;
	        this.Avaliable = true;
	    }

	    public abstract double calculatePrice();

	    public int getCarID() {
	        return CarID;
	    }

	    public void setCarID(int CarID) {
	        this.CarID = CarID;
	    }

	    public boolean isAvailable() {
	        return Avaliable;
	    }

	    public void setAvailable(boolean available) {
	        this.Avaliable = available;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public void setPrice(double price) {
	        this.price = price;
	    }

	    public int getHorsePower() {
	        return HorsePower;
	    }

	    public void setHorsePower(int HorsePower) {
	        this.HorsePower = HorsePower;
	    }

	    public String toString() {
	        return "Car ID: " + CarID + ", Available: " + Avaliable + ", Price: " + price + ", HorsePower: " + HorsePower;
	    }

}