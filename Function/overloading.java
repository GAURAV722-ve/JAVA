class A{
    int sum(int a, int b){
        return a+b;
    }

    double sum(double a, double b){
        return a+b;
    }
}

public class overloading {
    public static void main(String[] args) {
        A obj1 = new A();
        System.out.println("Sum 1 : "+obj1.sum(1,20));
        System.out.println("SUM 2 : "+obj1.sum(1.2, 3.6));
    }
}
