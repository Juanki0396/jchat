package com.github.juanki0396.jchat;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

public class Message implements Serializable {
    private static String CIPHER = "AES/CTR/NoPadding";
    private Integer userID;
    private Integer destID;
    private LocalDateTime time;
    private String content;

    public Message(Integer userID, Integer destID, LocalDateTime time, String content) {
        this.userID = userID;
        this.destID = destID;
        this.content = content;
        this.time = time;
    }

    public Message(Integer userID, Integer destID, String content) {
        this.userID = userID;
        this.destID = destID;
        this.content = content;
        this.time = LocalDateTime.now();
    }

    public Integer getUserID() {
        return this.userID;
    }

    public Integer getDestID() {
        return this.destID;
    }

    public LocalDateTime getTime() {
        return this.time;
    }

    public String getContent() {
        return this.content;
    }

    public String toString() {
        return String.format("[USER%d]: %s", this.userID, this.content);
    }

    public Message encrypt(SecretKey key, IvParameterSpec iv) throws Exception {
        Cipher cipher = Cipher.getInstance(CIPHER);
        cipher.init(Cipher.ENCRYPT_MODE, key, iv);
        String secureMsg = new String(cipher.doFinal(this.content.getBytes()));
        return new Message(this.userID, this.destID, this.time, secureMsg);
    }

    public Message decrypt(SecretKey key, IvParameterSpec iv) throws Exception {
        Cipher cipher = Cipher.getInstance(CIPHER);
        cipher.init(Cipher.DECRYPT_MODE, key, iv);
        String finalMsg = new String(cipher.doFinal(this.content.getBytes()));
        return new Message(this.userID, this.destID, this.time, finalMsg);
    }

}
