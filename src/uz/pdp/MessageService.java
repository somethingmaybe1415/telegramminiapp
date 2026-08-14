package uz.pdp;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static util.Scan.scanStr;
import static util.Scan.scanUUID;

public class MessageService {

    UserService userService = new UserService();
    FileService fileService = new FileService();

    public void sendMessage() {
        fileService.readAllUsers().forEach(System.out::println);
        UUID receiverId = scanUUID("Enter receiver id : ");
        String text = scanStr("Enter your text : ");
        UUID senderId = UserService.currentUser.getUuid();

        Message message = new Message(
                senderId,
                receiverId,
                text
        );
        fileService.writeMessageToFile(message);

    }

    public void mySentMessages() {
        List<Message> messages = fileService.readAllMessages();
        for (Message message : messages) {
            UUID currentUserUUID = UserService.currentUser.getUuid();
            if (message.getSenderId().equals(currentUserUUID)) {
                System.out.println(messages);
            }
        }
    }

    public void myReceivedMessages() {
        List<Message> messages = fileService.readAllMessages();
        for (Message message : messages) {
            UUID currentUserUUID = UserService.currentUser.getUuid();
            if (message.getReceiverId().equals(currentUserUUID)) {
                System.out.println(messages);
            }
        }
    }

    public void viewMessage() {
        myReceivedMessages();
        UUID messageUUID = scanUUID("choose the message you want to view : ");
        List<Message> messages1 = fileService.readAllMessages();
        List<Message> messages2 = new ArrayList<>();

        for (Message message : messages1) {
            if (message.getId().equals(messageUUID)) {
                message.setViewed(true);
            }
            messages2.add(message);
        }
        fileService.writeNewMessageToFile(messages2);

    }

    public void replyToMessage() {
        myReceivedMessages();
        UUID messageUUID = scanUUID("choose the message you want to reply : ");
        UUID receiverId = findReceiverId(messageUUID);
        String text = scanStr("Enter text : ");

        Message message = new Message(
                UserService.currentUser.getUuid(),
                receiverId,
                text
        );

        fileService.writeMessageToFile(message);

        System.out.println("Replied message successfully");


    }

    private UUID findReceiverId(UUID messageUUID) {

        for (Message message : fileService.readAllMessages()) {
            if (message.getId().equals(messageUUID)) {
                return message.getSenderId();
            }
        }
        return null;
    }
}
