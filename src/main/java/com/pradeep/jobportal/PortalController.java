package com.pradeep.jobportal;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api")
public class PortalController {
    private final PortalService service;
    private final AuthService auth;
    public PortalController(PortalService service, AuthService auth) { this.service = service; this.auth = auth; }

    @PostMapping("/login")
    public Dto.Session login(@Valid @RequestBody Dto.Login in) { return auth.login(in); }

    @PostMapping("/logout") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout(@RequestHeader(value = "Authorization", required = false) String h) { auth.logout(h); }

    @DeleteMapping("/candidate/applications/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void withdraw(@RequestHeader(value = "Authorization", required = false) String h, @PathVariable Long id) {
        service.withdraw(auth.require(h, Role.CANDIDATE), id);
    }

    @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED)
    public Dto.Me register(@Valid @RequestBody Dto.Register r) { return service.register(r); }

    @GetMapping("/jobs")
    public Dto.Paged jobs(@RequestParam(defaultValue = "") String q, @RequestParam(defaultValue = "0") int page) {
        return service.search(q, page);
    }

    @PostMapping("/employer/jobs") @ResponseStatus(HttpStatus.CREATED)
    public Dto.JobView post(@RequestHeader(value = "Authorization", required = false) String h, @Valid @RequestBody Dto.JobInput in) { return service.post(auth.require(h, Role.EMPLOYER), in); }

    @PutMapping("/employer/jobs/{id}")
    public Dto.JobView update(@RequestHeader(value = "Authorization", required = false) String h, @PathVariable Long id, @Valid @RequestBody Dto.JobInput in) {
        return service.update(auth.require(h, Role.EMPLOYER), id, in);
    }

    @DeleteMapping("/employer/jobs/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void close(@RequestHeader(value = "Authorization", required = false) String h, @PathVariable Long id) { service.close(auth.require(h, Role.EMPLOYER), id); }

    @GetMapping("/employer/jobs/{id}/applications")
    public List<Dto.AppView> applicants(@RequestHeader(value = "Authorization", required = false) String h, @PathVariable Long id) { return service.applicants(auth.require(h, Role.EMPLOYER), id); }

    @PatchMapping("/employer/applications/{id}")
    public Dto.AppView status(@RequestHeader(value = "Authorization", required = false) String h, @PathVariable Long id, @RequestParam Status status) {
        return service.setStatus(auth.require(h, Role.EMPLOYER), id, status);
    }

    @PostMapping("/candidate/jobs/{id}/apply") @ResponseStatus(HttpStatus.CREATED)
    public Dto.AppView apply(@RequestHeader(value = "Authorization", required = false) String h, @PathVariable Long id) { return service.apply(auth.require(h, Role.CANDIDATE), id); }

    @GetMapping("/candidate/applications")
    public List<Dto.AppView> mine(@RequestHeader(value = "Authorization", required = false) String h) { return service.mine(auth.require(h, Role.CANDIDATE)); }
}
