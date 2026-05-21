package com.library.util;

import org.mindrot.jbcrypt.BCrypt;

public class TestPassword {

    public static void main(String[] args) {

        String hash = BCrypt.hashpw("123456", BCrypt.gensalt());

        System.out.println(hash);
    }
}
