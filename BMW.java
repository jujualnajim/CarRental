
package carRental;

public class BMW extends Car {
	
	
	private double fuelEfficiency;

    public BMW(int CarID, double fuelEfficiency, double price, int HorsePower) {
        super(CarID, price, HorsePower);
        this.fuelEfficiency = fuelEfficiency;
    }

    public double calculatePrice() {
        return getPrice() * (1 + (1 / fuelEfficiency));
    }

    public String toString() {
        return super.toString() + ", Fuel Efficiency: " + fuelEfficiency;
    }

	public double getFuelEfficiency() {
		return fuelEfficiency;
	}

	public void setFuelEfficiency(double fuelEfficiency) {
		this.fuelEfficiency = fuelEfficiency;
	}

}