public class petljaWhile {
    public static void main(String[] args) {

        int a = 4;
 /*       while (a <= 30){
            System.out.println(a);
            a++;
        } */
        //Petlja while izvršava se isključivo ako je uvijet istinit
        while (a > 10) {
            System.out.println(a);
            a--; //smanji vrijednost varijable za 1
        }

//Petlja do while izvršava se makar jednom iako uvijet bude neistinit
        do while (a <10){
            System.out.println(a);
            a++;
        } while(a <10);

    }
}