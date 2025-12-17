package com.github.juanki0396.jchat.crypto;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

public class JChatCipher {

    public static byte[] AESencrypt(byte[] plainText, SecretKey key, IvParameterSpec iv) throws JChatCipherException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, key, iv);
            return cipher.doFinal(plainText);
        } catch (Exception e) {
            throw new JChatCipherException(e.getMessage());
        }
    }

    public static byte[] AESdecrypt(byte[] plainText, SecretKey key, IvParameterSpec iv) throws JChatCipherException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, key, iv);
            return cipher.doFinal(plainText);
        } catch (Exception e) {
            throw new JChatCipherException(e.getMessage());
        }
    }
}
