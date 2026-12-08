import java.util.Scanner;

public class UnosConsole {
    public  static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Unesi Prvi Broj");
        int a = sc.nextInt();
        System.out.println("Unesi Drugi Broj");
        int b = sc.nextInt();

        System.out.println("Prvi Broj je: " + a + ", Drugi broj je: " + b );


        System.out.println("Zbroj brojeva: " +(a + b));
        System.out.println("Razlika brojeva: " +(a - b));
        System.out.println("Mnozenje brojeva: " +(a * b));
        System.out.println("Djeljenje brojeva: " +(a / b));






    }
}
