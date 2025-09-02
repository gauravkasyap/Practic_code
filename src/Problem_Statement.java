//class A {
//  final public void example() {
//        System.out.println("A Class Method");
//    }
//}
//
//class B extends A {
//    @Override
//    public void example() {
//        System.out.println("B Class Method");
//    }
//
//}


class A {
    final void example() {
        System.out.println("Class A method");
    }
}

class B extends A {
    void demo() {
        System.out.println("Class B method");
    }
}

public class Problem_Statement {
    public static void main(String[] args) {
        B obj = new B();
        obj.example();
    }
}
