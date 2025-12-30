class Main
{
    public static void main(String[] args) {
        // Using EmailService
        NotificationChannel emailService = new EmailService();
        NotificationService emailNotificationService = new NotificationService(emailService);
        emailNotificationService.sendNotification("Hello via Email!");

        // Using SMSService
        NotificationChannel smsService = new SMSService();
        NotificationService smsNotificationService = new NotificationService(smsService);
        smsNotificationService.sendNotification("Hello via SMS!");
    }

}