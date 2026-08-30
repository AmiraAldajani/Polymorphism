public class Truck implements Vehicle{

    private String type;
    private int week;

    public Truck(){}

    public Truck(String type, int week) {
        this.type = type;
        this.week = week;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getWeek() {
        return week;
    }

    public void setWeek(int week) {
        this.week = week;
    }

    public double calculateRenatalCost() {
        return 500*week;
    }
    public void displayDetails(){
        System.out.println("Truck Type: "+type+"\nWeekly rent: $500\nRental Cost: "+calculateRenatalCost());
    }
    @Override
    public String toString() {
        return "\nTruck{" +
                "type='" + type + '\'' +
                ", week=" + week +
                '}';
    }
}
