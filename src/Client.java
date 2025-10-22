import java.time.LocalDate;

public class Client {
    //fält för klient
    final String namn, adress, mail, personnummer, medlemsnivå;
    final LocalDate datumköpt, senastUppdaterad;
    //construktor för klient
    Client(String namn, String adress, String mail, String personnummer,
           LocalDate datumköpt, LocalDate senastUppdaterad,String medlemsnivå){
        this.namn = namn;
        this.adress = adress;
        this.mail = mail;
        this.personnummer = personnummer;
        this.datumköpt = datumköpt;
        this.senastUppdaterad = senastUppdaterad;
        this.medlemsnivå = medlemsnivå;
    }
}
