package ucu.edu.ua;

import com.mailjet.client.ClientOptions;
import com.mailjet.client.MailjetClient;
import com.mailjet.client.MailjetRequest;
import com.mailjet.client.MailjetResponse;
import com.mailjet.client.errors.MailjetException;
import com.mailjet.client.resource.Emailv31;
import org.json.JSONArray;
import org.json.JSONObject;

public class MailSender {
    private String apiKey = "API_KEY";
    private String apiSecret = "API_SECRET";

    public void sendMail(MailInfo mailInfo) {
        MailjetClient client;
        MailjetRequest request;
        MailjetResponse response;

        client = new MailjetClient(ClientOptions.builder()
                .apiKey(apiKey)
                .apiSecretKey(apiSecret)
                .build());

        request = new MailjetRequest(Emailv31.resource)
                .property(Emailv31.MESSAGES, new JSONArray()
                        .put(new JSONObject()
                                .put(Emailv31.Message.FROM, new JSONObject()
                                        .put("Email", "tviy_email@ucu.edu.ua") // МАЄ БУТИ ВЕРИФІКОВАНИЙ У MAILJET
                                        .put("Name", "UCU Sender"))
                                .put(Emailv31.Message.TO, new JSONArray()
                                        .put(new JSONObject()
                                                .put("Name", mailInfo.getClient().getName())))
                                .put(Emailv31.Message.SUBJECT, "Notification")
                                .put(Emailv31.Message.TEXTPART, mailInfo.getMailContent())
                                .put(Emailv31.Message.HTMLPART, "<h3>" + mailInfo.getMailContent() + "</h3>")));

        try {
            response = client.post(request);
            System.out.println("Sent status: " + response.getStatus());
        } catch (MailjetException e) {
            System.err.println("Error sending mail: " + e.getMessage());
        }
    }
}