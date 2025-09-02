class TwoClass {
}
class CabServiceProvider {

    private String cabServiceProviderName;
    private int ratePerDay;

    public CabServiceProvider(String cabServiceProviderName, int ratePerDay) {
        this.cabServiceProviderName = cabServiceProviderName;
        this.ratePerDay = ratePerDay;
    }

    public double calculateRewardPrice(Driver driver) {
        float rating = driver.getAverageRating();

        if (rating >= 4.5f) {
            return ratePerDay * 10;
        } else if (rating >= 4.0f) {
            return ratePerDay * 5;
        } else {
            return 0;
        }
    }
}

class Driver {

    private String driverName;
    private float averageRating;

    public Driver(String driverName, float averageRating){
        this.driverName = driverName;
        this.averageRating = averageRating;
    }

    public String getDriverName(){
        return this.driverName;
    }

    public void setDriverName(String driverName){
        this.driverName = driverName;
    }

    public float getAverageRating(){
        return this.averageRating;
    }

    public void setAverageRating(float averageRating){
        this.averageRating = averageRating;
    }

    //DO NOT MODIFY THE METHOD
    public String toString(){
        return "Driver\ndriverName: " + this.driverName + "\naverageRating: " + this.averageRating;
    }
}

class Tester {

    public static void main(String args[]) {
        CabServiceProvider cabServiceProvider1 = new CabServiceProvider("Halo", 50);

        Driver driver1 = new Driver("Luke", 4.8f);
        Driver driver2 = new Driver("Mark", 4.2f);
        Driver driver3 = new Driver("David", 3.9f);

        Driver[] driversList = { driver1, driver2, driver3 };
        for (Driver driver : driversList) {
            System.out.println("Driver Name: " + driver.getDriverName());
            double bonus = cabServiceProvider1.calculateRewardPrice(driver);
            if (bonus > 0) {
                System.out.println("Bonus: $" + bonus + "\n");
            }
            else{
                System.out.println("Sorry, bonus is not available!");
            }
        }

        // Additional test case
        CabServiceProvider cabServiceProvider2 = new CabServiceProvider("Zoom", 60);
        Driver driver4 = new Driver("Anna", 4.6f);
        System.out.println("Driver Name: " + driver4.getDriverName());
        double bonus = cabServiceProvider2.calculateRewardPrice(driver4);
        if (bonus > 0) {
            System.out.println("Bonus: $" + bonus + "\n");
        }
        else {
            System.out.println("Sorry, bonus is not available!");
        }
    }
}
