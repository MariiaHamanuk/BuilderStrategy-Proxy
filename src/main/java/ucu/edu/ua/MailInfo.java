package ucu.edu.ua;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data@AllArgsConstructor
public class MailInfo {
    public Client client;
    public MailCode mailCode;
    public String getMailContent(){
        return mailCode.generate(client);
    }
}
