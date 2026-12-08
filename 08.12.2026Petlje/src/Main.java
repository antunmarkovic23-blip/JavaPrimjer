//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

 /*       int a = 30;

        System.out.println("******Primjeri uvjetovanja*****");
        System.out.println();

        //ako je izraz istinit ispisuje se blok naredbi u zagradi nakon izraza
        if (a > 30) {
            System.out.println("Broj " + a + " je veći od traženoga!");
        } else if (a == 30) { //provjera je li varijabla a jednaka (==) broju 30
            System.out.println("Broj " + a + " je jedank traženom broju!");
        } else {
            //ako izraz u zagradi nije istinit, izvršava se else blok naredbi
            System.out.println("Broj " + a + " je manji od traženog!");
        } */

 /*       int b = 4 ;
        if (b == 1) {
            System.out.println("Ocjena " + b + " je nedovoljan!");

        } else if(b == 2) {
            System.out.println("Ocjena " + b + " je dovoljan!");
        } else if(b == 3) {
            System.out.println("Ocjena " + b + " je dobar!");
        } else if(b == 4) {
            System.out.println("Ocjena " + b + " je vrlo dobar!");
        } else {
            System.out.println("Ocjena " + b + " je odličan!");
        } */

  /*      int ocjena = 3;
        System.out.println("Ocjena " + ocjena + " je XY!");
        System.out.println("********Naredba switch******");
        switch (ocjena){
            case 1:
                System.out.println("Nedovoljan");
                break;
            case 2:
                System.out.println("Dovoljan");
                break;
            case 3:
                System.out.println("Dobar");
                break;
            case 4:
                System.out.println("Vrlo dobar");
                break;
            case 5:
                System.out.println("Odličan");
                break;
            default:
                System.out.println("Nije upisana ispravna ocjena!");
        } */

 /*       int brojevi = 3;
        System.out.println("********Provjera parni/neparni brojevi do 5******");
        switch (brojevi){//grupiranje caseva zbog potrebe
            case 1:
            case 3:
            case 5:
                System.out.println("Neparan broj!");
                break;
            case 2:
            case 4:
                System.out.println("Paran broj!");
                break;
                default:
                System.out.println("Nije upisan broj do 5!");
        } */

        String dan = "srijeda";
        System.out.println("********Provjera radni/neradni dani u tjednu******");
        switch (dan){
            case "ponedjeljak":
            case "utorak":
            case "srijeda":
            case "četvrtak":
            case "petak":
                System.out.println("Radni dan!");
                break;
            case "subota":
            case "nedjelja":
                System.out.println("Neradni dan!");
                break;
            default:
                System.out.println("Nije upisan ispravan dan u tjednu!");












        }
}
    }
