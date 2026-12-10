import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Napišite Java program koji na ekranu ispisuje pravokutnik sastavljen od zvjezdica (*) dimenzije 4 retka i 7 stupaca
        /*
         *******
         *****
         *****
         *****
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("Unesi broj redaka:");
        int redovi = sc.nextInt();
        System.out.println("Unesi broj stupaca:");
        int stupci = sc.nextInt();

        //vanjska petlja koja ispisuje retke
        for (int i = 1; i <= redovi; i++) {
            //unutarnja petlja koja ispisuje zvjezdice u retku
            for (int j = 1; j <= stupci; j++) {

                System.out.print("*");
            }
            System.out.println();  //prebacuje ispis u novi red
        }
    }
}