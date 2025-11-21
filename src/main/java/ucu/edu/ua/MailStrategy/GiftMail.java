package ucu.edu.ua.MailStrategy;

import ucu.edu.ua.Client;
import ucu.edu.ua.MailCode;

public class GiftMail implements MailCode{
    @Override
    public String generate(Client client){
        return "забери вже свій подарунок з поштомату будь ласочка дорога %s".formatted(client.getName());
    }

}
