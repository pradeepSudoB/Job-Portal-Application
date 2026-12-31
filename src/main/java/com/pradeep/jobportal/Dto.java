package com.pradeep.jobportal;

import jakarta.validation.constraints.*;

public class Dto {
    public record Register(@NotBlank String name, @NotBlank @Email String email,
                           @Size(min = 8, max = 60) @NotNull String password, @NotNull Role role) {}
    public record JobInput(@NotBlank String title, @NotBlank String location,
                           @NotBlank @Size(max = 2000) String description) {}
    public record Login(@NotBlank String email, @NotBlank String password) {}
    public record Session(String token, String name, Role role) {}
    public record Paged(java.util.List<JobView> jobs, int page, int totalPages) {}
    public record Me(String name, String email, Role role) {}
    public record JobView(Long id, String title, String location, String description, String employer) {
        static JobView of(Job j) {
            return new JobView(j.getId(), j.getTitle(), j.getLocation(), j.getDescription(), j.getEmployer().getName());
        }
    }
    public record AppView(Long id, String job, String candidate, String email, Status status) {
        static AppView of(Application a) {
            return new AppView(a.getId(), a.getJob().getTitle(), a.getCandidate().getName(),
                    a.getCandidate().getEmail(), a.getStatus());
        }
    }
}
