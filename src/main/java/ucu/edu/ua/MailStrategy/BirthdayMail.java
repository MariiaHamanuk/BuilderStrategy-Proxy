package ucu.edu.ua.MailStrategy;

import ucu.edu.ua.Client;
import ucu.edu.ua.MailCode;

public class BirthdayMail implements MailCode {
    @Override
    public String generate(Client client){
        return "Hb dear %s!".formatted(client.getName());
    }
}
