package uz.pdp;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FileService {

    public void writeUserToFile(User user) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy, HH:mm:ss");
        String time = now.format(dateTimeFormatter);
        user.setDateTime(time);

        List<User> users = readAllUsers();
        users.add(user);

        File file = new File("file/user.txt");
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(file))) {
            objectOutputStream.writeObject(users);
            System.out.println("User written to file");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public User readUserFromFile(String username, String password) {
        List<User> users = readAllUsers();
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    public List<User> readAllUsers() {
        File file = new File("file/user.txt");
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file))) {
            return (List<User>) objectInputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }

    public void writeMessageToFile(Message message) {

        try (ObjectOutputStream objectOutputStream =
                     new ObjectOutputStream(new FileOutputStream("file/messages.txt", true))) {

            objectOutputStream.writeObject(List.of(message));
            System.out.println("Message written to file");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @SuppressWarnings("unchecked")
    public List<Message> readAllMessages() {
        File file = new File("file/messages.txt");
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Message>) objectInputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void writeNewMessageToFile(List<Message> messages) {
        try (ObjectOutputStream objectOutputStream =
                     new ObjectOutputStream(new FileOutputStream("file/messages.txt"))) {

            objectOutputStream.writeObject(messages);
            System.out.println("Message written to file");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
