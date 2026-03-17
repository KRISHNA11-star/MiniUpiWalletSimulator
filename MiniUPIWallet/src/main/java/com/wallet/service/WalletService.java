package com.wallet.service;

import com.wallet.dao.TransactionDAO;
import com.wallet.dao.UserDAO;
import com.wallet.model.User;
import com.wallet.util.WalletException;

public class WalletService {

    UserDAO userDAO = new UserDAO();
    TransactionDAO txnDAO = new TransactionDAO();

    public void transferMoney(String senderPhone, String receiverPhone, double amount) throws WalletException {

        User sender = userDAO.getUserByPhone(senderPhone);
        User receiver = userDAO.getUserByPhone(receiverPhone);

        if (sender == null || receiver == null)
            throw new WalletException("User not found");

        if (sender.getBalance() < amount)
            throw new WalletException("Insufficient balance");

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        userDAO.updateBalance(sender.getUserId(), sender.getBalance());
        userDAO.updateBalance(receiver.getUserId(), receiver.getBalance());

        txnDAO.saveTransaction(sender.getUserId(), receiver.getUserId(), amount);

        System.out.println("Money transferred successfully");
    }
}