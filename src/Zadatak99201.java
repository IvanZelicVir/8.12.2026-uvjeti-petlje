public class Zadatak99201 {
    public static void main(String[] args) {

        // Zadatak 1: zbroj parnih brojeva od 99 do 201
        int suma = 0;
        for (int a = 99; a <= 201; a++) {
            if (a % 2 == 0) {
                suma += a;
            }
        }
        System.out.println("Zbroj parnih od 99 do 201: " + suma);

        // Zadatak 2: umnožak brojeva između 44 i 55 (od 45 do 54)
        long umnozak = 1;
        for (int a = 45; a <= 54; a++) {
            umnozak *= a;
        }
        System.out.println("Umnožak od 45 do 54: " + umnozak);
    }
}