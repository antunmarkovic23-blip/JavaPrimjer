package model;

import java.time.LocalDateTime;

public class vrijeme {
    public static void main(String[] args) {
        // CTRL + SPACE DOVRŠAVANJE naziva naredbe koju započnem pisati
        LocalDateTime dt = LocalDateTime.now();
        System.out.println("Dan: " + dt.getDayOfMonth());
        System.out.println("Mjesec: " + dt.getMonth());
        System.out.println("Sat: " + dt.getHour());
        System.out.println("Trenutno model.vrijeme: " + dt);

    }
}
