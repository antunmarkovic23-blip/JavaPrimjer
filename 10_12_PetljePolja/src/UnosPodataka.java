import java.util.Scanner;

public class UnosPodataka {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Unesi prvi broj:");
        int a = Integer.parseInt(sc.nextLine()); //konverzija pretvorba String (teksta) u broj
        System.out.println("Unesi drugi broj:");
      int b = Integer.parseInt(sc.nextLine()); //konverzija pretvorba String (teksta) u broj

        //Unesi 2 broja, veći od unesenih brojeva zapiši u varijablu c i ispiši vrijednost varijable c

        int c;
        if (a > b) {
            c = a;
        } else {
            c = b;
        }
        //korištenje ternarnog operatora ?

        c =(a > b) ? a : b;  //ako je a veci od b vrijednost var a ide u c ako je lazana ide b

        System.out.println("Varijabla c ima vrijednost: " + c);
    }
}
