package tn.tunisiadive.booking.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import tn.tunisiadive.booking.model.DiveSession;

@FeignClient(name = "dive-service")
public interface DiveRestClient {
    @GetMapping("/api/sessions/{id}")
    DiveSession getSession(@PathVariable("id") int id);

    @PostMapping("/api/sessions/{id}/reserve")
    boolean reserve(@PathVariable("id") int id);
}
