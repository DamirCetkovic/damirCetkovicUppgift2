package introduktionTillProgrammering;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UppgiftTest {

    @Test
    void testEnLinje() {
        Uppgift uppgift = new Uppgift();
        String inmatning = "Hej";

        uppgift.addRader(inmatning);
        uppgift.totalTecken(inmatning);
        uppgift.addOrd(inmatning);

        assertEquals(1, uppgift.antalRader, "Antal rader ska vara 1");
        assertEquals(3, uppgift.antalTecken, "Antal tecken ska vara 3");
        assertEquals(1, uppgift.antalOrd, "Antal ord ska vara 1");
        assertEquals("Hej", uppgift.maxOrd, "Längsta ordet ska vara 'Hej'");
    }

    @Test
    void testFleraLinjer() {
        Uppgift uppgift = new Uppgift();

        uppgift.addRader("Hej");
        uppgift.totalTecken("Hej");
        uppgift.addOrd("Hej");

        uppgift.addRader("Damir");
        uppgift.totalTecken("Damir");
        uppgift.addOrd("Damir");

        uppgift.addRader("Cetkovic");
        uppgift.totalTecken("Cetkovic");
        uppgift.addOrd("Cetkovic");

        assertEquals(3, uppgift.antalRader, "Antal rader ska vara 3");
        assertEquals(3 + 5 + 8, uppgift.antalTecken, "Antal tecken ska vara summan av alla rader");
        assertEquals(3, uppgift.antalOrd, "Antal ord ska vara 3");
        assertEquals("Cetkovic", uppgift.maxOrd, "Längsta ordet ska vara 'Cetkovic'");
    }

    @Test
    void testTomOchSpecialTecken() {
        Uppgift uppgift = new Uppgift();
        String empty = "";
        String special = "!@#";
        // Tom rad
        uppgift.addRader(empty); uppgift.totalTecken(empty); uppgift.addOrd(empty);
        // Specialtecken som en "ord" utan mellanslag
        uppgift.addRader(special); uppgift.totalTecken(special); uppgift.addOrd(special);

        assertEquals(2, uppgift.antalRader, "Antal rader ska vara 2");
        assertEquals(0 + 3, uppgift.antalTecken, "Antal tecken ska vara 3 (bara'!@#')");
        assertEquals(1, uppgift.antalOrd, "Antal ord ska vara 1 ( endst '!@#')");
        assertEquals("!@#", uppgift.maxOrd, "Längsta ordet ska vara '!@#");
    }
    @Test
    void testFleraMaxOrd() {
        Uppgift uppgift = new Uppgift();

        String[] inputs = {"damir laura"};
        for (int i = 0; i < inputs.length; i++) {
            String inmatning = inputs[i];
            uppgift.addRader(inmatning);
            uppgift.totalTecken(inmatning);
            uppgift.addOrd(inmatning);
        }
        assertEquals(1, uppgift.antalRader, "Antal rader ska vara 1");
        assertEquals(2, uppgift.antalOrd, "Antal ord ska vara 2");
        assertEquals("damir, laura", uppgift.maxOrd, "Båda orden ska vara med i maxOrd");
    }
}
