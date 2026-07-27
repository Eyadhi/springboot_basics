package dependencyinjection;

class BadEmailService{
    public void sendEmail(String email){
        System.out.println("Welcome Email is sended to :"+email);
    }
}

class BadUserService{
    private BadEmailService emailService = new BadEmailService();

    public void register(String email){
        System.out.println("User saved in the database");
        emailService.sendEmail(email);
    }
}

interface NotificationService{
    void send(String email);
}

class SmsService implements NotificationService{
    @Override
    public void send(String email){
        System.out.println("Sms is sended to :"+email);
    }
}
class EmailService implements NotificationService{
    @Override
    public void send(String email){
        System.out.println("Email is sended to :"+email);
    }
}

class UserService {
    private NotificationService notificationService;

    public UserService(NotificationService notificationService){
        this.notificationService = notificationService;
    }

    public void register(String email){
        System.out.println("User saved in the database");
        notificationService.send(email);
    }
}
public class Main {
    public static void main(String[] args) {
        BadUserService user = new BadUserService();
        user.register("babu@gmail.com");

        NotificationService service = new EmailService();
        
        UserService user1 = new UserService(service);
        user1.register("babu@gmail.com");
    }
}
