class Studentp{
    private int STIPEND =100;
    private int studentId;
    private int aggregateMarks;
    
    public double calculateTotalStipend(){
        if (getAggregateMarks() >= 85 && getAggregateMarks() < 90) {
            return STIPEND + 10;
        } else if (getAggregateMarks() >= 90 && getAggregateMarks() < 95) {
            return STIPEND + 15;
        } else if (getAggregateMarks() >= 95 && getAggregateMarks() <= 100) {
            return STIPEND + 20;
        } else {
            return STIPEND;
        }
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int student) {
        this.studentId = student;
    }

    public int getAggregateMarks() {
        return aggregateMarks;
    }

    public void setAggregateMarks(int aggregateMarks) {
        this.aggregateMarks = aggregateMarks;
    }

    public int getSTIPEND() {
        return STIPEND;
    }
}

public class FinalExercise_1 {
    public static void main(String[] args) {
        Studentp student1 = new Studentp();
        student1.setStudentId(1212);
        student1.setAggregateMarks(93);

        double totalStipend = student1.calculateTotalStipend();
        System.out.println("The final stipend of " + student1.getStudentId()+" is $" + totalStipend);

        Studentp student2 = new Studentp();
        student2.setStudentId(1222);
        student2.setAggregateMarks(84);

        totalStipend = student2.calculateTotalStipend();
        System.out.println("The final stipend of " + student2.getStudentId()+" is $" + totalStipend);
    }
}
