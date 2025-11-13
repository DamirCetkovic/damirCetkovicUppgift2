package introduktionTillProgrammering;

public class Uppgift {
    public int antalRader = 0;      // Räknar antal rader
    public int antalTecken = 0;     // Räknar antal tecken
    public int antalOrd = 0;        // Räknar antal tecken
    public String maxOrd = "";      // Längsta ordet
    public int maxOrdStorlek = 0;   // Längden på maxOrd

    // Metod för ny inmatning
    public void addRader(String inmatning) {
        antalRader++;               // Ökar antalet rader
    }

    // Metod till antal tecken
    public void totalTecken(String inmatning) {
        antalTecken += inmatning.length();    // Antal tecken i inmatning + total
    }

    // Metod till antal ord och längsta ord
    public void addOrd(String inmatning) {
        int ordIRad = 0;                     // Räknar ord i den här raden
        String ord = "";                     // Bygger upp ett ord tecken för tecken

        for (int i = 0; i < inmatning.length(); i++) {
            char c = inmatning.charAt(i);

            if (c != ' ') {                         // Tecken i ett ord
                ord = ord + c;                      // Lägg till bokstav i ordet
            } else {                                // Mellanslag -> ordet avslutas
                if (!ord.equals("")) {
                    ordIRad++;

                    // Jämför längd och uppdatera lista med längsta ord
                    if (ord.length() > maxOrdStorlek) {
                        maxOrdStorlek = ord.length();
                        maxOrd = ord;
                    } else if (ord.length() == maxOrdStorlek && !maxOrd.contains(ord)) {
                        if (maxOrd.equals("")) {
                            maxOrd = ord;
                        } else {
                            maxOrd = maxOrd + ", " + ord;
                        }
                    }
                    ord = ""; // Börja på nytt ord
                }
            }
        }
        // Efter sista ordet i raden
        if (!ord.equals("")) {
                ordIRad++;

                if (ord.length() > maxOrdStorlek) {
                    maxOrdStorlek = ord.length();
                    maxOrd = ord;
                } else if (ord.length() == maxOrdStorlek && !maxOrd.contains(ord)) {
                    if (maxOrd.equals("")) {
                        maxOrd = ord;
                    } else {
                        maxOrd = maxOrd + ", " + ord;
                    }
                }
        }
        antalOrd += ordIRad; // Lägg till, till total

    }

    // Kontrollera ordet 'stop'
    boolean omOrdStop(String inmatning) {
        return inmatning.equalsIgnoreCase("Stop");      // equalsIgnoreCase = sToP
    }

    // Metod för att skriva ut resultatet
    public void skrivUtResultat() {
        System.out.println("Antal rader: " + antalRader);
        System.out.println("Totalt antal tecken: " + antalTecken);
        System.out.println("Total antal ord: " + antalOrd);

        System.out.println("Längsta ordet/orden: ");
        if (maxOrd.equals("")) {
            System.out.println("-"); // Ingen ord hittat
        } else {
            System.out.println(maxOrd);
        }
    }
}




