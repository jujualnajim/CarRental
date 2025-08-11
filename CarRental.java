package carRental;

public class CarRental {
    private String CarRentalName;
    private Car[] cars;
    private Booking[] bookings;
    private int numCars, numBookings;

    public CarRental(String name, int maxBookings) {
        CarRentalName = name;
        cars = new Car[200];  
        numCars = 0;
        bookings = new Booking[maxBookings];
        numBookings = 0;
    }

    public boolean addCar(Car car) {
        if (numCars < cars.length) {  // Aggregation
            cars[numCars] = car;
            numCars++;
            return true;
        }
        return false;
    }

    public boolean addBooking(Booking booking) {
        if (numBookings < bookings.length) {
            bookings[numBookings] = new Booking(booking);  // Composition
            numBookings++;
            return true;
        }
        return false;
    }

    public boolean cancelBooking(String id, int carId) {
        for (int i = 0; i < numBookings; i++) {
            if (bookings[i].getID().equals(id) && bookings[i].getCar().getCarID() == carId) {
                bookings[i].CheckOut();
                bookings[i] = bookings[numBookings - 1];
                numBookings--;
                bookings[numBookings] = null;
                return true;
            }
        }
        return false;
    }

    public Booking searchBooking(String id, int carId) {
        for (int i = 0; i < numBookings; i++) {
            if (bookings[i].getID().equals(id) && bookings[i].getCar().getCarID() == carId) {
                return bookings[i];
            }
        }
        return null;
    }

    public Car searchCar(int id) {
        for (int i = 0; i < numCars; i++) {
            if (cars[i].getCarID() == id) {
                return cars[i];
            }
        }
        return null;
    }

    public Car[] getAllAvailable() {
        Car[] availableCars = new Car[numCars];
        int j = 0;
        for (int i = 0; i < numCars; i++) {
            if (cars[i].isAvailable()) {
                availableCars[j++] = cars[i];
            }
        }
        return availableCars;
    }
}