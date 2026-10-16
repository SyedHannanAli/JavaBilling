package com.example.billing.service;

import com.example.billing.dao.UserDao;
import com.example.billing.model.SessionUser;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final UserDao users;

    public LoginService(UserDao users) {
        this.users = users;
    }

    public Optional<SessionUser> authenticate(String username, String password) {
        return users.findByCredentials(username, digest(password));
    }

    private static String digest(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            return HexFormat.of().formatHex(md.digest(password.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
