package com.wallet.model;

import java.sql.Timestamp;

public class Transaction {

    private int txnId;
    private int senderId;
    private int receiverId;
    private double amount;
    private Timestamp date;

    public int getTxnId() { return txnId; }

    public void setTxnId(int txnId) { this.txnId = txnId; }

    public int getSenderId() { return senderId; }

    public void setSenderId(int senderId) { this.senderId = senderId; }

    public int getReceiverId() { return receiverId; }

    public void setReceiverId(int receiverId) { this.receiverId = receiverId; }

    public double getAmount() { return amount; }

    public void setAmount(double amount) { this.amount = amount; }

    public Timestamp getDate() { return date; }

    public void setDate(Timestamp date) { this.date = date; }
}