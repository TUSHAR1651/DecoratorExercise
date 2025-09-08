package com.example.notifications;

/**
 * Starter demo that uses only the existing Email notifier.
 * TODOs guide you to add decorators and compose them.
 */
public class Demo {
    public static void main(String[] args) {
        Notifier base = new EmailNotifier("user@example.com");

        base.notify("Baseline email only.");

        Notifier emailAndSms = new SmsDecorator(base, "+91-99999-11111");
        emailAndSms.notify("Email + SMS combo.");

        Notifier emailAndWhatsApp = new WhatsAppDecorator(base, "user_wa");
        emailAndWhatsApp.notify("Email + WhatsApp combo.");

        Notifier emailAndSlack = new SlackDecorator(base, "alerts");
        emailAndSlack.notify("Email + Slack combo.");

        Notifier fullCombo = new SlackDecorator(
                                new WhatsAppDecorator(base, "user_wa"),
                                "deployments");
        fullCombo.notify("Email + WhatsApp + Slack combo.");
    }
}
