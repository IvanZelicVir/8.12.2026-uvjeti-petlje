public class PetljaWhile {
    public static void main(String[] args) {


     int a = 18;
        while (a <= 20) {
            System.out.println(a);
            a++; //povecaje vrijednost za 1
            a+=2;
     }

        while (a > 10) {
            System.out.println(a);
            a--; //smanji vrijednost za 1
        }

        System.out.println("do while");
        do {
            System.out.println(a);
            a++;
        } while(a < 10);



    }
}
