// Java Class Methods - Customized Version

public class Main5 {

    // Method to display acceleration information
    public void startDriving() {
        System.out.println("Your car is now running at full power!");
    }

    // Method to display the maximum speed
    public void displaySpeed(int speedLimit) {
        System.out.println("The maximum speed of this car is " + speedLimit + " km/h.");
    }

    // Main method
    public static void main(String[] args) {

        // Create a car object
        Main5 myVehicle = new Main5();

        // Call the methods using the object
        myVehicle.startDriving();
        myVehicle.displaySpeed(220);
    }
}