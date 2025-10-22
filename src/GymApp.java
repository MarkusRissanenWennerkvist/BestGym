import javax.swing.*;
import java.time.LocalDate;
import java.util.List;

public class GymApp {

    public void HanteringAvKund() {
        //hämtning av databasen (listan) + ett nytt kundhanterings objekt
        List<Client> clients = Reception.getClientInfo("src/Info.txt");
        kundhantering sökning = new kundhantering();

        //fel hantering vid misslyckad läsning av receptions info hämtningen
        if (clients == null || clients.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Kunde inte läsa kunddatabasen.",  "Fel ", JOptionPane.ERROR_MESSAGE);
            return;
        }
        //Loop + start
        while (true) {
            String input = JOptionPane.showInputDialog(
                    null,
                    "Hej och välkommen till Best Gym Ever\n" +
                            "vänligen ange personnummer (ex: 851020-6728) eller fullstädigt namn. \n\n" +
                            "Avbryt för att avsluta! " + "\n\nInpassering:",
                            "Inloggning",
                            JOptionPane.QUESTION_MESSAGE
            );
            //Avbryt
            if (input == null) {
                JOptionPane.showMessageDialog(null, "Avslutar ha en bra dag!");
                break;
            }
            //Tomt fält
            input = input.trim();
            if (input.isEmpty()){
                JOptionPane.showMessageDialog(
                        null,
                        "Tomt fält. Försök igen. ",
                        "Ogiltig inmatning ",
                        JOptionPane.WARNING_MESSAGE);
                        continue;
            }
            //mall för hur input får skrivas
            boolean ärPersonnummer = input.matches("\\d{6}-\\d{4}");
            boolean ärNamn = input.matches("[A-Za-zÅÄÖåäö]+([ -][A-Za-zÅÄÖåäö]+)+");

            //varning för ogiltig input (matchar inte mallen)
            if (!ärPersonnummer && !ärNamn) {
                JOptionPane.showMessageDialog(null,
                        "Ogiltigt format.\nSkriv ett personnummer (YYMMDD-XXXX) \n" +
                                "eller ett fullständigt namn.",
                        "Ogiltig inmatning",
                        JOptionPane.WARNING_MESSAGE);
                continue;
            }

            //sökningen efter input klient
            Client c = sökning.findClient(input, clients);

            //om klienten inte hittas blir den obehörig, samt så får man pröva igen om man vill
            if (c == null) {
                int val = JOptionPane.showConfirmDialog(
                        null,
                        "Hittades inte i registret, (individen är därför obehörig).\n Vill du försöka igen?",
                        "Ingen träff",
                        JOptionPane.YES_NO_OPTION
                );
                if (val == JOptionPane.NO_OPTION){
                    JOptionPane.showMessageDialog(null, "Avslutar, ha en bra dag!");
                    break;}
                continue; // YES → fråga igen
            }
            //om klienten är aktiv loggas detta i pt filen + display av medlems nivå
            if (sökning.isActive(c, LocalDate.now())) {
                sökning.loggPtVisit(c, "src/PT.txt");
                JOptionPane.showMessageDialog(null,
                        "Nuvarande medlem (" + c.medlemsnivå + ")\n" +
                                "Namn: " + c.namn + "\nPersonnummer: " + c.personnummer + "\n" +
                                "Inträde loggat i PT-filen.",
                        "Kund funnen", JOptionPane.INFORMATION_MESSAGE);
            } else {//annars får man bara bekräftelse på att den är en F.d.
                JOptionPane.showMessageDialog(null,
                        "F.d. kund (senaste betalning > 1 år sedan)\n" +
                                "Namn: " + c.namn + "\nPersonnummer: " + c.personnummer,
                        "Kund funnen", JOptionPane.INFORMATION_MESSAGE);
            }
            //man får söka igen om ma vill det är bara att välja ja eller nej
            int ny = JOptionPane.showConfirmDialog(null,
                    "Vill du söka efter en annan kund?",
                    "Ny sökning", JOptionPane.YES_NO_OPTION);
            if (ny == JOptionPane.NO_OPTION) {
                JOptionPane.showMessageDialog(null,
                        "Avslutar, ha en bra dag!");
                break;
            }

        }
    }

}
