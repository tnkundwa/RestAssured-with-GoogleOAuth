package pojo;

public class EmailBody {
    private String from;
    private String to;
    private String subject;
    private String body;

    public EmailBody(){

    }

    public EmailBody(String from, String to, String subject, String body){
        this.from = from;
        this.to = to;
        this.subject = subject;
        this.body = body;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getFormattedMime() {
        return "From: " + this.from + "\n" +
                "To: " + this.to + "\n" +
                "Subject: " + this.subject + "\n" +
                "\n" +
                this.body;
    }
}
