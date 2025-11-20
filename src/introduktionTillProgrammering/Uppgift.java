package introduktionTillProgrammering;

public class Uppgift {
    private int antalRader = 0;      // Räknar antal rader
    private int antalTecken = 0;     // Räknar antal tecken (inklusive mellanslag)
    private int antalOrd = 0;        // Räknar totalt antal ord
    private String maxOrd = "";      // Längsta ordet("" -> ord separerade med komma)
    private int maxOrdStorlek = 0;   // Längden på maxOrd (antal tecken)

    // Metod att registrera en ny inmatning (räknar endast rader)
    public void addRader(String inmatning) {
        antalRader++;
    }

    // Metod för att samla totalt antal tecken (inkl. mellanslag)
    public void totalTecken(String inmatning) {
        antalTecken += inmatning.length();    // Räknar antal tecken i raden (inklusive blanksteg)
    }

    // Metod för att räkna ord i en rad och uppdatera maxOrd
    public void addOrd(String inmatning) {
        int ordIRad = 0;                     // Räknar ord i den här raden
        String ord = "";                     // Bygger upp ett ord tecken för tecken

        for (char c : inmatning.toCharArray()) { // för-each över tecken
            if (c != ' ') {
                ord += c;  // lägg till tecken i ord
            } else {
                ordIRad += hanteraOrd(ord);
                ord = "";  // Nollställ ordet efter mellanslag
            }
        }
        ordIRad += hanteraOrd(ord); // Hantera sista ordet om raden inte slutar med mellanslag
        antalOrd += ordIRad;        //  Lägg till ord i totalen
    }
    // Privat metod för att uppdatera maxOrd och returnera 1 om ordet är giltigt
    private int hanteraOrd(String ord) {
        if (ord.equals("")) return 0;  // Ignorera tomma strängar

        if (ord.length() > maxOrdStorlek) {     // Om ordet är längre än tidigare längsta
            maxOrdStorlek = ord.length();       // Uppdatera längsta längden
            maxOrd = ord;                       // Spara det nya längsta ordet
        } else if (ord.length() == maxOrdStorlek && !maxOrd.contains(ord)) { // Om ordet är lika långt och inte finns i listan
            if (maxOrd.equals("")) maxOrd = ord; //Om listan är tom, lägg in ordet
            else maxOrd = maxOrd + ", " + ord;  // Annars läg till ordet med komma
        }
        return 1; // Returnera 1 eftersom ordet ät giltigt
        }
    // Kontrollera om användaren skrev ordet 'stop'
    public boolean omOrdStop(String inmatning) {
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

    public int getAntalRader() {
        return antalRader;
    }

    public int getAntalTecken() {
        return antalTecken;
    }

    public int getAntalOrd() {
        return antalOrd;
    }

    public String getMaxOrd() {
        return maxOrd;
    }
}




