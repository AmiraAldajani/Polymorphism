public class Bike implements Vehicle {

    private String brand;
    private int hour;

    public Bike(){}

    public Bike(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public int getHour() {
        return hour;
    }
    public void setHour(int hour) {
        this.hour = hour;}

    public double calculateRenatalCost() {
        return 10*hour;
    }
    public void displayDetails(){
        System.out.println("Bike Brand: "+brand+"\nHourly rent: $10\nRental Cost: "+calculateRenatalCost());
    }

    @Override
    public String toString() {
        return "\nBike{" +
                "brand='" + brand + '\'' +
                ", hour=" + hour +
                '}';
    }
}
