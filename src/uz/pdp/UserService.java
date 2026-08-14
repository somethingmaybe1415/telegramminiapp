package uz.pdp;

import util.Scan;

import java.util.Objects;
import java.util.UUID;

public class UserService {
    private volatile User user;
    public static User currentUser;
    private FileService fileService = new FileService();

    public void register() {

        Thread thread = getThread();
        try {
            thread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if (user == null) {
            return;
        }


        Runnable runnable1 = () -> fileService.writeUserToFile(user);
        Thread thread1 = new Thread(runnable1, "Thr_2");
        thread1.start();
        try {
            thread1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        user = null;
    }

    private Thread getThread() {
        Thread thread = new Thread(
                () -> {
                    System.out.println("::: Register :::");
                    String fullName = Scan.scanStr("Enter full name: ");
                    String username = Scan.scanStr("Enter username: ");
                    String password = Scan.scanStr("Enter password: ");
                    user = new User(UUID.randomUUID(), fullName, username, password);
                    System.out.println("User successfully registered");
                }
                , "Thr_1");
        thread.start();
        return thread;
    }


    public boolean login() {
        System.out.println("::: Login :::");
        String username = Scan.scanStr("Enter username: ");
        String password = Scan.scanStr("Enter password: ");
        User user = fileService.readUserFromFile(username, password);
        currentUser = user; // set current user
        String fullName = user.getFullName();
        if (Objects.nonNull(fullName)) {
            System.out.println("Welcome back " + fullName);
            return true;
        } else {
            System.out.println("User not found");
            return false;
        }
    }


}

