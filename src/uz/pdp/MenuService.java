package uz.pdp;

import util.Scan;

public class MenuService {
    UserService userService = new UserService();
    MessageService messageService = new MessageService();

    public void authMenu() {
        while (true) {
            String menu = """
                    ::: Welcome :::
                    1. Register
                    2. Login
                    0. Exit
                    """;

            System.out.println(menu);

            int choose = Scan.scanInt("Enter your choose: ");
            switch (choose) {
                case 1 -> userService.register();
                case 2 -> {
                    if (userService.login()) mainMenu();
                }
                case 0 -> System.exit(0);
                default -> System.out.println("0-2 gacha raqam yozing!");
            }
        }
    }

    public void mainMenu() {
        while (true) {
            String menu = """
                    ::: Welcome :::
                    1. send message
                    2. my sent messages
                    3. my received messages
                    4. view message
                    5. reply to the message
                    0. Exit
                    """;

            System.out.println(menu);

            int choose = Scan.scanInt("Enter your choose: ");
            switch (choose) {
                case 1 -> messageService.sendMessage();
                case 2 -> messageService.mySentMessages();
                case 3 -> messageService.myReceivedMessages();
                case 4 -> messageService.viewMessage();
                case 5 -> messageService.replyToMessage();
                case 0 -> authMenu();
                default -> System.out.println("Enter numbers between 1-5 ‼️");
            }
        }
    }
}
