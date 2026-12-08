import java.util.Scanner;

public class UnosKonzola {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Unesi prvi broj:");
        int a = sc.nextInt();
        System.out.println("Unesi drugi broj:");
        int b = sc.nextInt();

        System.out.println("Prvi broj je: " + a + ", a drugi broj: " + b);
        System.out.println("Zbroj brojeva:  " + (a + b));



    }
}
