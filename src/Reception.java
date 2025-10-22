import javax.imageio.IIOException;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Reception {

    //analyserar info filen och sparar alla rader utom den första som sin egna klient i en lista
public static List<Client> getClientInfo(String fileName){
    List<Client> list = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

        String rad;
        Boolean huvudRad = true;
        while ((rad = br.readLine())!= null){
            rad = rad.trim();
            if (rad.isEmpty()) continue;
            if (huvudRad) {huvudRad = false; continue; }
            String[] p = rad.split(";\\s*");
            if (p.length != 7){
                System.err.println("Felaktig rad (för få/många fält): ");
                continue;
            }//alla klienter sparas i listan där varje position eller rad är en hel klient p indexerar fälten i klienterna
            // client(p1,p2,p3,etc..)
            list.add(new Client(
                    p[0].trim(),//Namn
                    p[1].trim(),//Adress
                    p[2].trim(),//Mail adress
                    p[3].trim(),//Personnummer
                    LocalDate.parse(p[4].trim()),//Datum för köp
                    LocalDate.parse(p[5].trim()),//Datum senast uppdaterat
                    p[6].trim()//Medlemsnivå
            ));
        }
    }catch (Exception e){
        System.out.println("Fel: "+ e.getMessage());
    }
    return list;
    }
}
