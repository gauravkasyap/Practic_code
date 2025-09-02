//***********Method Overriding - Assignment 1****************
class Faculty{
    private String name;
    private float basicSalary;
    private float bonusPercentage;
    private float carAllowancePercentage;
    public Faculty(String name,float basicSalary){
        this.name = name;
        this.basicSalary = basicSalary;
        this.bonusPercentage = 4f;
        this.carAllowancePercentage =2.5f;
    }
    public float calculateSalary(){
        float bonus = (basicSalary*bonusPercentage/100);
        float carAllowance = (basicSalary*carAllowancePercentage/100);
        return basicSalary+bonus+carAllowance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(float basicSalary) {
        this.basicSalary = basicSalary;
    }

    public float getBonusPercentage() {
        return bonusPercentage;
    }

    public void setBonusPercentage(float bonusPercentage) {
        this.bonusPercentage = bonusPercentage;
    }

    public float getCarAllowancePercentage() {
        return carAllowancePercentage;
    }

    public void setCarAllowancePercentage(float carAllowancePercentage) {
        this.carAllowancePercentage = carAllowancePercentage;
    }
}

class OfficeStaff extends Faculty{
    private String designation;

    public OfficeStaff(String name,float basicSalary,String designation){
        super(name,basicSalary);
        this.designation = designation;
    }
    @Override
    public float calculateSalary(){
        float baseSalary = super.calculateSalary();
        return switch (designation) {
            case "Accountant" -> 10000f + baseSalary;
            case "Clerk" -> 7000f + baseSalary;
            case "Peon" -> 4500f + baseSalary;
            default -> baseSalary;
        };
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
}

class Teacher extends Faculty{
    private String qualification;

    public Teacher(String name,float basicSalary,String qualification){
        super(name, basicSalary);
        this.qualification = qualification;
    }
    @Override
    public float calculateSalary() {
        float baseSalary = super.calculateSalary();
        switch (qualification) {
            case "Doctoral":
            case "Doctor":
                return baseSalary + 20000;
            case "Masters":
                return baseSalary + 18000;
            case "Bachelors":
            case "Bachelor":
                return baseSalary + 15500;
            case "Associate":
                return baseSalary + 10000;
            default:
                return baseSalary;
        }
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }
}

//public class MethodOverridingAssignment1 {
//    public static void main(String[] args) {
//        Teacher teacher = new Teacher("Caroline", 30500f, "Masters");
//        OfficeStaff officeStaff = new OfficeStaff("James", 24000f, "Accountant");
//
//        System.out.println("Teacher Details\n***************");
//        System.out.println("Name: "+teacher.getName());
//        System.out.println("Qualification: "+teacher.getQualification());
//        System.out.println("Total salary: $" + Math.round(teacher.calculateSalary()*100)/100.0);
//        System.out.println();
//
//        System.out.println("Office Staff Details\n***************");
//        System.out.println("Name: "+officeStaff.getName());
//        System.out.println("Designation: "+officeStaff.getDesignation());
//        System.out.println("Total salary: $" + Math.round(officeStaff.calculateSalary()*100)/100.0);
//
//    }
//}

//***********************Method Overriding - Assignment 2***********

class Event{
    private String eventName;
    private String participantName;
    private double registrationFee;

    public Event(String eventName, String participantName){
        this.eventName = eventName;
        this.participantName = participantName;
    }

    public void registerEvent(){
        switch (eventName) {
            case "Singing":
                registrationFee=8;
                break;
            case "Dancing":
                registrationFee=10;
                break;
            case "DigitalArt":
                registrationFee=12;
                break;
            case "Acting":
               registrationFee=15;
               break;
            default:
                setRegistrationFee(0);
        }
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getParticipantName() {
        return participantName;
    }

    public void setParticipantName(String participantName) {
        this.participantName = participantName;
    }

    public double getRegistrationFee() {
        return registrationFee;
    }

    public void setRegistrationFee(double registrationFee) {
        this.registrationFee = registrationFee;
    }
}

class SoloEvent extends Event{
   private int participantNo;

    public SoloEvent(String eventName,String participantName, int participantNo){
        super(eventName,participantName);
        this.participantNo=participantNo;
    }

    @Override
    public void registerEvent() {
        super.registerEvent();
    }

    public int getParticipantNo() {
        return participantNo;
    }

    public void setParticipantNo(int participantNo) {
        this.participantNo = participantNo;
    }
}

class TeamEvent extends Event{
    private int noOfParticipants;
    private int teamNo;

    public TeamEvent(String eventName,String participantName, int noOfParticipants, int teamNo){
        super(eventName,participantName);
        this.noOfParticipants = noOfParticipants;
        this.teamNo = teamNo;
    }

    @Override
    public void registerEvent() {
        double baseFee;
        switch (getEventName()) {
            case "Singing":
                baseFee = 4;
                break;
            case "Dancing":
                baseFee = 6;
                break;
            case "DigitalArt":
                baseFee = 8;
                break;
            case "Acting":
                baseFee = 10;
                break;
            default:
                baseFee = 0;
        }
        setRegistrationFee(baseFee * noOfParticipants);
    }

    public int getNoOfParticipants() {
        return noOfParticipants;
    }

    public void setNoOfParticipants(int noOfParticipants) {
        this.noOfParticipants = noOfParticipants;
    }

    public int getTeamNo() {
        return teamNo;
    }

    public void setTeamNo(int teamNo) {
        this.teamNo = teamNo;
    }
}

class TesterPo {

    public static void main(String[] args) {

        SoloEvent soloEvent = new SoloEvent("Dancing", "Jacob", 1);
        soloEvent.registerEvent();
        if (soloEvent.getRegistrationFee() != 0) {
            System.out.println("Thank You " + soloEvent.getParticipantName()
                    + " for your participation! Your registration fee is $" + soloEvent.getRegistrationFee());
            System.out.println("Your participant number is " + soloEvent.getParticipantNo());

        } else {
            System.out.println("Please enter a valid event");
        }

        System.out.println();
        TeamEvent teamEvent = new TeamEvent("Acting", "Serena", 5, 1);
        teamEvent.registerEvent();
        if (teamEvent.getRegistrationFee() != 0) {
            System.out.println("Thank You " + teamEvent.getParticipantName()
                    + " for your participation! Your registration fee is $" + teamEvent.getRegistrationFee());
            System.out.println("Your team number is " + teamEvent.getTeamNo());
        } else {
            System.out.println("Please enter a valid event");
        }
    }
}
