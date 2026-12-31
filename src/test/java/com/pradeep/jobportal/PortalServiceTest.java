package com.pradeep.jobportal;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest @ActiveProfiles("test")
class PortalServiceTest {
    @Autowired PortalService service;

    @Test
    void candidateCannotApplyTwice() {
        service.register(new Dto.Register("E", "e@test.com", "password1", Role.EMPLOYER));
        service.register(new Dto.Register("C", "c@test.com", "password1", Role.CANDIDATE));
        Long id = service.post("e@test.com", new Dto.JobInput("Dev", "Hyderabad", "Java")).id();
        service.apply("c@test.com", id);
        assertThrows(DataIntegrityViolationException.class, () -> service.apply("c@test.com", id));
    }
}
