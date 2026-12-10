import java.util.Arrays;

public class JavaPolja {
    public static void main(String[] args) {

        int[] brojevi = new int[5];
        brojevi[0] = 11;
        brojevi[1] = 22;
        brojevi[2] = 33;
        brojevi[3] = 44;
        brojevi[4] = 55;
        //  brojevi[5] = 66 ;

        System.out.println("*** Ispis sadržaja kolekcije/polja ***");
        for (int i : brojevi) {
            System.out.println(i);
        }
// primjer polja
        int[] poljeCijelihBrojeva = new int[]{2, 4, 6, 8, 10};
        int[] poljeCijelihBrojeva1 = {23, 4, 16, 8, 10};

        System.out.println("***Ispis pojedinih indexa polja****");
        System.out.println("Index 3.: " + poljeCijelihBrojeva[3]);
        //    System.out.println("Index 6.: " + poljeCijelihBrojeva[6]);
        System.out.println("***Ispis veličine******");
        System.out.println("Veličina polja je: " + poljeCijelihBrojeva1.length);

        System.out.println("****Sortiranje polja***********");
        Arrays.sort(poljeCijelihBrojeva1); //sortiranje brojeva od manjeg prema vecem
        for (int i : poljeCijelihBrojeva1) {
            System.out.println(i);
        }

        System.out.println("****ispis unatrag****");
        for (int i = poljeCijelihBrojeva.length - 1; i >= 0; i--) {
            System.out.println(poljeCijelihBrojeva[i]);
        }

        System.out.println("***Metoda fill*****");
        Arrays.fill(poljeCijelihBrojeva, 3);
        for (int i : poljeCijelihBrojeva) {
            System.out.println(i);
        }
    }
}