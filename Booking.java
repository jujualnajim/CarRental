package carRental;

public class Booking {
    private String FullName;
    private String Mobile;
    private String ID;
    private Car car;
    private int NumOfDays;
    private double TotalPrice;

    public Booking(String FullName, String Mobile, String ID) {
        this.FullName = FullName;
        this.Mobile = Mobile;
        this.ID = ID;
    }

    public Booking(Booking obj) {
        this.FullName = obj.FullName;
        this.Mobile = obj.Mobile;
        this.ID = obj.ID;
        this.NumOfDays = obj.NumOfDays;
        this.car = obj.car;
        this.TotalPrice = obj.TotalPrice;
    }

    public void CheckIn(Car car, int days) {
        NumOfDays = days;
        this.car = car;
        car.setAvailable(false);
        TotalPrice = NumOfDays * this.car.calculatePrice();
    }

    public void CheckOut() {
        if (car.isAvailable()) {
            System.out.println("This booking is already checked out before.");
        } else {
            car.setAvailable(true);
            System.out.println("Check-out is done.");
        }
    }

    public String toString() {
        return "Name: " + FullName + ", Mobile: " + Mobile +
               "\nID: " + ID + "\nCar: " + car +
               "\nDays booked: " + NumOfDays +
               "\nTotal Price: " + TotalPrice;
    }

    public String getID() {
        return ID;
    }

    public Car getCar() {
        return car;
    }
}