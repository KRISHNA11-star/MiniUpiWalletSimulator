package com.wallet.ui;

import com.wallet.dao.TransactionDAO;
import com.wallet.dao.UserDAO;
import com.wallet.model.User;
import com.wallet.service.WalletService;

import java.util.Scanner;

public class WalletApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        WalletService service = new WalletService();
        TransactionDAO txnDAO = new TransactionDAO();

        while (true) {

            System.out.println("\n==== MINI UPI WALLET ====");

            System.out.println("1 Create User");
            System.out.println("2 Transfer Money");
            System.out.println("3 View Transactions");
            System.out.println("4 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("Enter Name");
                    String name = sc.next();

                    System.out.println("Enter Phone");
                    String phone = sc.next();

                    System.out.println("Initial Balance");
                    double balance = sc.nextDouble();

                    User user = new User(name, phone, balance);

                    userDAO.createUser(user);
                    break;

                case 2:

                    System.out.println("Sender Phone");
                    String s = sc.next();

                    System.out.println("Receiver Phone");
                    String r = sc.next();

                    System.out.println("Amount");
                    double amt = sc.nextDouble();

                    try {
                        service.transferMoney(s, r, amt);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case 3:

                    txnDAO.showTransactions();
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}