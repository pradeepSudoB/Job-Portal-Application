package com.pradeep.jobportal;

import java.time.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @Transactional
public class AuthService {
    private final UserRepository users;
    public AuthService(UserRepository users) { this.users = users; }

    public Dto.Session login(Dto.Login in) {
        User u = users.findByEmail(in.email().toLowerCase())
                .filter(x -> Passwords.matches(in.password(), x.getPassword()))
                .orElseThrow(() -> new UnauthorizedException("Wrong email or password"));
        String token = Passwords.newToken();
        u.signIn(Passwords.sha256(token), Instant.now().plus(Duration.ofHours(8)));
        return new Dto.Session(token, u.getName(), u.getRole());
    }

    public User require(String header) {
        if (header == null || !header.startsWith("Bearer ")) throw new UnauthorizedException("Please log in");
        return users.findByTokenHash(Passwords.sha256(header.substring(7)))
                .filter(u -> u.getTokenExpiry().isAfter(Instant.now()))
                .orElseThrow(() -> new UnauthorizedException("Session expired, log in again"));
    }

    public String require(String header, Role role) {
        User u = require(header);
        if (u.getRole() != role) throw new SecurityException("Only for " + role.name().toLowerCase() + "s");
        return u.getEmail();
    }

    public void logout(String header) { require(header).signOut(); }
}
