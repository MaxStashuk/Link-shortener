package pl.edu.pja.tpo10.controllers;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.edu.pja.tpo10.exceptions.LinkNotFoundException;
import pl.edu.pja.tpo10.models.Link;
import pl.edu.pja.tpo10.services.LinkService;

import java.net.URI;

@RestController
@RequestMapping("/r")
public class RedirectController {

    private final LinkService linkService;

    public RedirectController(LinkService linkService) {
        this.linkService = linkService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Void> redirect(@PathVariable String id) {
        try {
            Link link = linkService.getLink(id);
            linkService.incrementVisits(id);
            
            String sanitizedUrl = link.getTargetUrl().trim();
            if (!sanitizedUrl.matches("^https?://.*")) {
                sanitizedUrl = "http://" + sanitizedUrl;
            }
            
            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(URI.create(sanitizedUrl));
            
            return new ResponseEntity<>(headers, HttpStatus.FOUND);
        } catch (LinkNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
} 