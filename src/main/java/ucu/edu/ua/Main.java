package ucu.edu.ua;

import ucu.edu.ua.MailStrategy.BirthdayMail;
import ucu.edu.ua.MailStrategy.GiftMail;

public class Main {
    public static void main(String[] args) {
        Client client = new Client("Oles", 32, Gender.MALE, "oles@example.com");
        MailBox mailBox = new MailBox();
        mailBox.addMailInfo(new MailInfo(client, new BirthdayMail()));
        mailBox.addMailInfo(new MailInfo(client, new GiftMail()));
        mailBox.sendAll();

        MyImage myImage = new ProxyImage("test.jpg");
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        myImage.display();
        myImage.display();
    }
}