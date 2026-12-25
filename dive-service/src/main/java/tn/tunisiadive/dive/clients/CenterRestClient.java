package tn.tunisiadive.dive.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import tn.tunisiadive.dive.model.DiveSite;

@FeignClient(name = "center-service")
public interface CenterRestClient {
    @GetMapping("/api/sites/{id}")
    DiveSite getSite(@PathVariable("id") int id);
}
