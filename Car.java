public class Car implements Vehicle {

    private String model;
    private int days;

    public Car(){}

    public Car(String model, int days) {
        this.model = model;
        this.days = days;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public double calculateRenatalCost() {
     return 50*days;
    }

    public void displayDetails(){
        System.out.println("Car Model: "+model+"\nDaily rent: $50\nRental Cost: "+calculateRenatalCost());
    }

    @Override
    public String toString() {
        return "\nCar{" +
                "model='" + model + '\'' +
                ", days=" + days +
                '}';
    }
}
