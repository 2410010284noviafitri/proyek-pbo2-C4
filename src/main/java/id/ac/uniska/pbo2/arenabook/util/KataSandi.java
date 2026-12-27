/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.util;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class KataSandi {
    private KataSandi() { }

    public static boolean cocok(char[] sandi, String tersimpan) {
        String[] bagian = tersimpan.split(":");
        if (bagian.length != 3) {
            return false;
        }
        try {
            byte[] salt = Base64.getDecoder().decode(bagian[1]);
            byte[] benar = Base64.getDecoder().decode(bagian[2]);
            PBEKeySpec spec = new PBEKeySpec(sandi, salt, Integer.parseInt(bagian[0]),
                    benar.length * 8);
            byte[] coba = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
            return MessageDigest.isEqual(benar, coba);
        } catch (GeneralSecurityException | IllegalArgumentException e) {
            return false;
        }
    }
}