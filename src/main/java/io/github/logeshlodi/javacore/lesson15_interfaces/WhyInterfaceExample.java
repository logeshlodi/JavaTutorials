package io.github.logeshlodi.javacore.lesson15_interfaces;

import java.util.List;

/**
 * Lesson 15.1: why interfaces? Code to what something can do, not to what it is.
 *
 * <p>{@code ReportPublisher} only knows that a {@code ReportSender} can {@code send}. It works with email, Slack or
 * any sender written later, and a test can pass in a fake sender. An interface is a contract: a class can
 * implement many interfaces, even though it can extend only one class.
 */
public class WhyInterfaceExample {

    interface ReportSender {
        String send(String report);
    }

    static class EmailSender implements ReportSender {
        @Override
        public String send(String report) {
            return "emailed '" + report + "'";
        }
    }

    static class ChatSender implements ReportSender {
        @Override
        public String send(String report) {
            return "posted '" + report + "' to the team chat";
        }
    }

    static class ReportPublisher {
        void publish(String report, List<ReportSender> senders) {
            for (ReportSender sender : senders) {
                System.out.println(sender.send(report));
            }
        }
    }

    public static void main(String[] args) {
        new ReportPublisher().publish("Nightly run: 120 passed", List.of(new EmailSender(), new ChatSender()));
    }
}
