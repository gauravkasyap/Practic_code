// class Tester {
//
//    public static int[] findLeapYears(int year) {
//        //Implement your code here and change the return value accordingly
//        int Year = year;
//        int i1 = 15;
//        int[] leapYears = new int[i1];
//        if (Year % 4 == 0 && Year % 400 == 0) {
//            for (int i = 0; i < i1; i++) {
//                int j = Year + 4 * i;
//                leapYears[i] = j;
//            }
//        }
//
//        return leapYears;
//    }
//    public static void main(String[] args) {
//        int year = 2000;
//        int[] leapYears;
//        leapYears=findLeapYears(year);
//        for ( int index = 0; index<leapYears.length && index<leapYears[0]; index++ ) {
//            System.out.println(leapYears[index]);
//        }
//    }
//}
//

//public class Testerioi {
//    public static String Ster(String str){
//        StringBuilder news = new StringBuilder();
//        for (char A = 'a'; A<='z';A++){
//            for (int i = 0; i <str.length();i++){
//                char c = str.charAt(i);
//                if (c==A){
//                    news.append(c);
//                }
//            }
//        }
//        return news.toString();
//    }
//    public static void main(String[] args) {
//        String words = "jjndjf";
//        System.out.println(Ster(words));
//    }
//}

//class Subject {
//    private static String subjectName;
//
//    Subject(String subjectName) {
//        this.subjectName = subjectName;
//    }
//    public static String getSubjectName(){
//        return subjectName;
//    }
//    public  void setSubjectName(String subjectName){
//        this.subjectName =subjectName;
//    }
//    public static void main(String args[]) {
//        Subject subject = new Subject("Maths");
//        Student student = new Student(101, "Nate", subject);
//        student.displayDetails();
//    }
//}

//class Student {
//    private int rollNo;
//    private String studentName;
//    private Subject subject;
//
//    Student(int rollNo, String studentName, Subject subject) {
//        this.rollNo = rollNo;
//        this.studentName = studentName;
//        this.subject = subject;
//    }
//
//
//    public void displayDetails() {
//        System.out.println("Student Name: " + studentName);
//        System.out.println("Subject Name: " + Subject.getSubjectName());

        // We cannot directly access the private member of the class Subject
        // To access the private members of aggregated class, we will have to
        // make use of the getter and setter methods

        // Add the getter and setter methods to class Subject and modify the
        // displayDetails method accordingly

//    }
//}
//
//class Employee {
//    Employee() {
//        System.out.println("Employee constructor invoked");
//    }
//}
//
//class Manager extends Employee {
//    Manager() {
//        System.out.println("Manager constructor invoked");
//    }
//}
//
//class Testerioi {
//    public static void main(String[] args) {
//        Manager manager = new Manager();
//    }
//}


class Camera {
    private String brand;
    private double cost;

    public Camera() {
        this.brand = getBrand();
    }

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public double getCost() {
        return cost;
    }
    public void setCost(double cost) {
        this.cost = cost;
    }
}

class DigitalCamera extends Camera {
    private int memory;

    public DigitalCamera(String brand, double cost) {
        this.memory = 16;
        this.setCost(cost);
        this.setBrand(brand);
    }

    public int getMemory() {
        return memory;
    }
    public void setMemory(int memory) {
        this.memory = memory;
    }
}

class Testerioi {
    public static void main(String[] args) {
        DigitalCamera camera = new DigitalCamera("Canon",100);
        System.out.println(camera.getBrand()+" "+camera.getCost()+" "+camera.getMemory());
    }
}