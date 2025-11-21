package ucu.edu.ua.MailStrategy;

import ucu.edu.ua.Client;
import ucu.edu.ua.MailCode;

public class UcuMail implements MailCode {
    @Override
    public String generate(Client client){
        return "Слава Ісусу Христу! Шановинй %s перенесіть будь ласка дедлайн лесона! дякую!".formatted(client.getName());
    }
}
