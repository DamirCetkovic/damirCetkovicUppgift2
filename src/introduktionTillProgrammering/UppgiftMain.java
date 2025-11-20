package introduktionTillProgrammering;

import java.util.Scanner;

public class UppgiftMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);       // Skapar en scanner
        Uppgift uppgift = new Uppgift();                // och Logik - objekt

        System.out.println("Skriv ett ord (eller 'stop' för att avsluta)");

        // Loop tills användaren skriver "stop"
        while (true) {
            // Kontrollera om användaren vill avsluta programmet
            String inmatning = scanner.nextLine();
            if (uppgift.omOrdStop(inmatning)) break;
            // Bearbetar den inmatade rade: räknar rader, tecken och ord
            uppgift.addRader(inmatning);
            uppgift.totalTecken(inmatning);
            uppgift.addOrd(inmatning);

            System.out.println("Du skrev: " + inmatning);
        }
        // Stänger scanner och skriver resultat
        scanner.close();
        System.out.println("Programmet är avslutat");
        uppgift.skrivUtResultat();
    }
}
