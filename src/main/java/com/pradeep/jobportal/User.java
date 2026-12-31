package com.pradeep.jobportal;

import jakarta.persistence.*;

@Entity @Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String name;
    @Column(unique = true, nullable = false) private String email;
    private String password;
    @Enumerated(EnumType.STRING) private Role role;

    private String tokenHash;
    private java.time.Instant tokenExpiry;

    protected User() {}
    public User(String name, String email, String password, Role role) {
        this.name = name; this.email = email; this.password = password; this.role = role;
    }
    public void signIn(String hash, java.time.Instant expiry) { tokenHash = hash; tokenExpiry = expiry; }
    public void signOut() { tokenHash = null; tokenExpiry = null; }
    public java.time.Instant getTokenExpiry() { return tokenExpiry; }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
}
