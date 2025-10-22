import javax.swing.*;
import java.io.FileWriter;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class kundhantering {

    //hittar klienten från listan baserat på person nummer eller namn
    public Client findClient(String query, List<Client> clients){
        String q = query.trim().toLowerCase(Locale.ROOT);
        for (Client c : clients) {
            if (c.personnummer.equalsIgnoreCase(q)|| c.namn.toLowerCase(Locale.ROOT).equals(q)){
                return c;
            }
        }
        return null;
    }
    //kollar ifall medlemmen som matchade är aktiv eller inte
    boolean isActive(Client c, LocalDate today){
        LocalDate cutoff = today.minusYears(1);
        return c.senastUppdaterad.isAfter(cutoff);
    }
    //loggar den aktiva medllemen i PT filen
     void loggPtVisit(Client c, String LoggFil){
        LocalDateTime ts = LocalDateTime.now(ZoneId.systemDefault());
        DateTimeFormatter fmt = DateTimeFormatter
                .ofPattern("yyyy-MM-dd HH:mm:ss")
                .withLocale(new java.util.Locale("sv","SE"));

        String rad = c.namn + ";" + c.personnummer + ";" + ts.format(fmt);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(LoggFil, true))){
            bw.write(rad);
            bw.newLine();
        }catch (IOException e){
            JOptionPane.showMessageDialog(null, "Kunde inte skriva PT-logg: " + e.getMessage(),
                    "Loggfel", JOptionPane.WARNING_MESSAGE);
        }
    }

}
