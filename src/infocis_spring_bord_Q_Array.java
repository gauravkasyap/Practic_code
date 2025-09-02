public class infocis_spring_bord_Q_Array {

    //******************Assignment_1************************

    private String[] TeacherName;
    private String[] Subject ;
    private double[] Salary ;

    public String[] getTeacherName(){
        return TeacherName;
    }

    public void setTeacherName(String[] teacherName) {
        this.TeacherName = teacherName;
    }

    public String[] getSubject() {
        return Subject;
    }

    public void setSubject(String[] subject) {
        Subject = subject;
    }

    public double[] getSalary() {
        return Salary;
    }

    public void setSalary(double[] salary) {
        Salary = salary;
    }

    public void Teacher(String[] TeacherName, String[] Subject, double[] Salary ){
        for (int i = 0; i<TeacherName.length;i++){
            System.out.print("Name: "+TeacherName[i]+" , ");
            System.out.print("Subject: "+Subject[i]+" , ");
            System.out.println("Salary: "+Salary[i]);
        }
    }
//*****************Assignment_2*****************
    public static double[] findDetails(double[] salary){
        double[] Salary= salary;
        double Average = 0;
        double g =0,l=0;
        for (int i = 0;i<Salary.length; i++){
            double j = Salary[i];
            Average =Average+j;
        }
        double AverageSalary = Average/Salary.length;
        for (int i =0; i<Salary.length;i++){
            if (AverageSalary<Salary[i]){
                g++;
            } else if (AverageSalary>Salary[i]) {
                l++;
            }
        }
        return new double[]{AverageSalary,g,l};
    }
// ***********************Assignment_3*************************
    public static int[] findLeapYears(int year){
        int i1 = 15;
        int[] leapYears = new int[i1];
        if (year%4==0 && year%400==0){
            for (int i = 0; i < i1; i++){
             int j = year+4*i;
            leapYears[i]=j;
            }
        }
        return leapYears;
    }
    // ************************Assignment_4************************
    public static int[] findNumbers(int num1, int num2) {
        int[] numbers = new int[6];
        if(num1<num2){
            int p=-1;
            for(int i =0; i<6;i++){
                int j = 15*i;
                if(j%15==0 && j!=0 && j>=num1 && num2<99 && j<=num2 ){
                    p++;
                    numbers[p]=j;
                }
            }
        }
        return numbers;
    }
    public static void main(String[] args) {

        // ********************Assignment_1****************

       infocis_spring_bord_Q_Array problem = new infocis_spring_bord_Q_Array();
       problem.setTeacherName(new String[]{"Alex", "John", "Sam", "Maria"}) ;
       problem.setSubject(new String[]{"Java Fundamental","RDBMS","Networking","Python"});
       problem.setSalary(new double[]{1200L,800L,900L,900L});
       problem.Teacher(problem.TeacherName,problem.Subject, problem.Salary);

        // ************************Assignment_2***********

        double[] salary = { 23500.0, 25080.0, 28760.0, 22340.0, 19890.0 };
        double[] details = findDetails(salary);
        System.out.println("Average salary: "+ details[0]);
        System.out.println("Number of salaries greater than the average salary: "+ details[1]);
        System.out.println("Number of salaries lesser than the average salary: "+ details[2]);

        // ***************Assignment_3************

        int year = 1000;
        int[] leapyears;
        leapyears = findLeapYears(year);
        for(int i = 0; i<leapyears.length && i<leapyears[0]; i++){
            System.out.print(leapyears[i]+" ");
        }

        //*****************Assignment_4**************

        int num1 = 10;
        int num2 = 200;

       int[] numbers = findNumbers(num1, num2);
        if (numbers[0] == 0) {
            System.out.println("There is no such number!");
        } else {
            for (int index = 0; index <= numbers.length - 1; index++ ) {
                if (numbers[index] == 0) {
                    break;
                }
                        System.out.println(numbers[index]);
            }
        }
    }
}
