package com.ems.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {
    
    // Encrypt password using BCrypt
    public static String encryptPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }
    
    // Verify password against encrypted hash
    public static boolean verifyPassword(String password, String encryptedPassword) {
        try {
            return BCrypt.checkpw(password, encryptedPassword);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}