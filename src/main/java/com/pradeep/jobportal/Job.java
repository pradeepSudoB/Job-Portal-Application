package com.pradeep.jobportal;

import jakarta.persistence.*;

@Entity
public class Job {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String title;
    private String location;
    @Column(length = 2000) private String description;
    private boolean open = true;
    @ManyToOne(optional = false) private User employer;

    protected Job() {}
    public Job(User employer) { this.employer = employer; }
    public void update(String title, String location, String description) {
        this.title = title; this.location = location; this.description = description;
    }
    public void close() { open = false; }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public boolean isOpen() { return open; }
    public User getEmployer() { return employer; }
}
