package introduktionTillProgrammering;

import java.util.Scanner;

public class UppgiftMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);       // Skapar en scanner
        Uppgift uppgift = new Uppgift();                // och Logik - objekt

        System.out.println("Skriv ett ord:");

        // Loop tills användaren skriver "stop"
        while (true) {
            String inmatning = scanner.nextLine();
            if (uppgift.omOrdStop(inmatning)) break;            // Stoppa om ordet är 'stop'
            System.out.println("Du skrev: " + inmatning);


            uppgift.addRader(inmatning);
            uppgift.totalTecken(inmatning);
            uppgift.addOrd(inmatning);
        }
        // Stänger scanner och skriver resultat
        scanner.close();
        System.out.println("Programmet är avslutat");
        uppgift.skrivUtResultat();
    }
}
