//********************Assignment_1*******************
package travelInformation;

public class AssigmentSet4 {
    public class Traveler {
        private final int customerId = 1001;
        private int travelerId;
        private int baggageAmount;
        private int expiryyear;
        private boolean nocStatus;
        public int getTravelerId() {
            return travelerId;
        }
        public void setTravelerId(int pravelerId) {
            this.travelerId = pravelerId;
        }
        public int getbaggageAmount() {
            return baggageAmount;
        }
        public void setBaggageAmount(int haggageAmount) {
            baggageAmount = haggageAmount;
        }
        public int getExpiryyear() {
            return expiryyear;
        }
        public void setExpiryyear(int oxpiryyear) {
            this.expiryyear = oxpiryyear;
        }
        public boolean isNocStatus() {
            return nocStatus;
        }
        public void setNocStatus(boolean locStatus) {
            this.nocStatus = locStatus;
        }
        public int getId() {
            return customerId;
        }
        public boolean checkBaggage() {
            boolean ret = false;
            if (this.baggageAmount >= 0 && this.baggageAmount <= 40) {
                nocStatus = true;
                ret = true;
            } else {
                nocStatus = true;
               // System.out.println("Invalid baggage amount");
            }
            return ret;
        }
    }
}

//*********************Assignment_2***************

class Participant {
    private static int counter=1000;
    private String registratinId;
    private String name;
    private long contactNo;
    private String city;
    //Implement your code here
    public Participant(String franklin, long l, String texas) {
        this.name= franklin;
        this.contactNo= l;
        this.city = texas;
        this.registratinId = "D"+(++counter);
    }
    public String getregistratinId(){
        return registratinId;
    }

    public static int getcounter(){
        return counter;
    }
    public void setcounter(int counter){
        Participant.counter = counter;
    }
    public String getname(){
        return name;
    }
    public void setname(String name){
        this.name=name;
    }
    public long getcontacNo(){
        return contactNo;
    }
    public void setcontacNo(long contactNo){
        this.contactNo = contactNo;
    }
    public String getcity(){
        return city;
    }
    public void setcity(String city){
        this.city = city;
    }
}

class Tester {

    public static void main(String[] args) {

        Participant participant1 = new Participant("Franklin", 7656784323L, "Texas");
        Participant participant2 = new Participant("Merina", 7890423112L, "New York");

        //Create more objects and add them to the participants array for testing your code

        Participant[] participants = { participant1, participant2 };

        for (Participant participant : participants) {
            System.out.println("Hi "+participant.getname()+"! Your registration id is "+participant.getregistratinId());
        }

    }
}

//*************************Assignment_3****************************
class Booking{
    //Implement your code here
    private String costumerEmail;
    private int setRequired;
    private boolean isBooked;
    private static int setsAvilabels = 400;
    public Booking(String customerEmail, int seatsRequired){
        this.costumerEmail = customerEmail;
        this.setRequired = seatsRequired;
        if (setsAvilabels >= seatsRequired) {
            isBooked = true;
            setsAvilabels -= seatsRequired;
        } else {
            isBooked = false;
        }
    }
    public String getCostumerEmail(){
        return costumerEmail;
    }
    public void setCostumerEmail(String costumerEmail){
        this.costumerEmail = costumerEmail;
    }
    public int getSetRequired(){
        return setRequired;
    }
    public void setSetRequired(int setRequired){
        this.setRequired=setRequired;
    }
    public boolean isBooked(){
        return isBooked;
    }
    public void setBooked(boolean isBooked){
        this.isBooked = isBooked;
    }
    public static int getSetsAvilabels(){
        return setsAvilabels;
    }
}

class tester {
    public static void main(String[] args) {
        Booking booking1 = new Booking("jack@email.com", 100);
        Booking booking2 = new Booking("jill@email.com", 350);

        //Create more objects and add them to the bookings array for testing your code

        Booking[] bookings = { booking1, booking2 };

        for (Booking booking : bookings) {
            if (booking.isBooked()) {
                System.out.println(booking.getSetRequired()+" seats successfully booked for "+booking.getCostumerEmail());
            }
            else {
                System.out.println("Sorry "+booking.getCostumerEmail()+", required number of seats are not available!");
                System.out.println("Seats available: "+Booking.getSetsAvilabels());
            }
        }
    }
}

