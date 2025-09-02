class Student{
    //Implement your code here
    private String studentName;
    private int[] testScores;
    private String testResult;
    private int testNumber;


    public Student(String studentName){
        this.studentName=studentName;
        this.testScores =new int[4];
    }
    public void generateResult(){

    }
    public void setTestScore(int testNumber,int testScore){
        if (testNumber >= 0 && testNumber < testScores.length) {
            this.testScores[testNumber] = testScore;
        }
    }
    public String getStudentName(){
        return studentName;
    }
    public void setStudentName(String studentName){
        this.studentName=studentName;
    }
    public int[] getTestScore(){
        return testScores;
    }
    public String getTestResult(){
        return testResult;
    }
    public void setTestResult(String testResult){
        this.testResult = testResult;
    }
    protected double getAverageScore() {
        int sum = 0;
        for (int score : testScores) {
            sum += score;
        }
        return sum / 4.0;
    }
}

class UndergraduateStudent extends Student{
    //Implment your code here
    public UndergraduateStudent(String studentName){
        super(studentName);
    }
    public void generateResult(){
        double avg = getAverageScore();
        if (avg >= 60) {
            setTestResult("Pass");
        } else {
            setTestResult("Fail");
        }
    }

}

class GraduateStudent extends Student{
    //Implment your code here
    public GraduateStudent(String  studentName){
        super(studentName);
    }
    public void generateResult(){
        double avg = getAverageScore();
        if (avg >= 70) {
            setTestResult("Pass");
        } else {
            setTestResult("Fail");
        }
    }

}

class AbstractExercise1 {

    public static void main(String[] args) {
        UndergraduateStudent undergraduateStudent = new UndergraduateStudent("Philip");
        undergraduateStudent.setTestScore(0, 70);
        undergraduateStudent.setTestScore(1, 69);
        undergraduateStudent.setTestScore(2, 71);
        undergraduateStudent.setTestScore(3, 55);

        undergraduateStudent.generateResult();

        System.out.println("Student name: "+undergraduateStudent.getStudentName());
        System.out.println("Result: "+undergraduateStudent.getTestResult());

        System.out.println();

        GraduateStudent graduateStudent = new GraduateStudent("Jerry");
        graduateStudent.setTestScore(0, 70);
        graduateStudent.setTestScore(1, 69);
        graduateStudent.setTestScore(2, 71);
        graduateStudent.setTestScore(3, 55);

        graduateStudent.generateResult();

        System.out.println("Student name: "+graduateStudent.getStudentName());
        System.out.println("Result : "+graduateStudent.getTestResult());

        //Create more objects of the classes for testing your code
    }
}
