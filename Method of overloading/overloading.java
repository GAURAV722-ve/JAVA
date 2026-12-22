import java.util.Scanner;

class calculator{
    int sum(int a, int b){
        return a+b;
    }

    int sum(int a, int b, int c){
        return a+b+c;
    }

}

public class overloading {
    public static void main(String[] args) {

        calculator c = new calculator();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter input : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int d = sc.nextInt();

        System.out.println("Sum : "+c.sum(a,b));
        System.out.println("Sum : "+c.sum(a,b,d));

    }
}
