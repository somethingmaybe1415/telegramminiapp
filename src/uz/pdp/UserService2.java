package uz.pdp;

import util.Scan;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;

public class UserService2 {
    private volatile User user;

    public void register() {
        Runnable runnable = (() -> {
            System.out.println("::: Register :::");
            String fullName = Scan.scanStr("Enter full name: ");
            String username = Scan.scanStr("Enter username: ");
            String password = Scan.scanStr("Enter password: ");
            user = new User(UUID.randomUUID(), fullName, username, password);
        });
        Thread thread = new Thread(runnable, "Thr_1");
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if (user == null) {
            return;
        }


        Runnable runnable1 = () -> writeToFile(user);
        Thread thread1 = new Thread(runnable1, "Thr_2");
        thread1.start();
        try {
            thread1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        user = null;
    }

    private void writeToFile(User user) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("file/user.txt", true))) {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy, HH:mm:ss");
            String time = now.format(dateTimeFormatter);
            bufferedWriter.write(user.toString() + time + " " + "\n");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void login() {
        System.out.println("::: Login :::");
        String username = Scan.scanStr("Enter username: ");
        String password = Scan.scanStr("Enter password: ");
        String fullName = readFile(username, password);
        if (Objects.nonNull(fullName)) {
            System.out.println("Welcome back " + fullName);
        } else System.out.println("User not found");
    }

    private String readFile(String username, String password) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("file/user.txt"))) {
            while (bufferedReader.ready()) {
                String user = bufferedReader.readLine();
                String[] split = user.split(", ");
                if (split[2].equals(username) && split[3].equals(password)) {
                    return split[1];
                }
            }
            return null;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}