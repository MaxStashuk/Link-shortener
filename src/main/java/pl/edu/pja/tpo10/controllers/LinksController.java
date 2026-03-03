package pl.edu.pja.tpo10.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.edu.pja.tpo10.exceptions.InvalidPasswordException;
import pl.edu.pja.tpo10.exceptions.LinkNotFoundException;
import pl.edu.pja.tpo10.models.Link;
import pl.edu.pja.tpo10.models.LinkDto;
import pl.edu.pja.tpo10.models.ResponseDto;
import pl.edu.pja.tpo10.services.DtoMapper;
import pl.edu.pja.tpo10.services.LinkService;

@RestController
@RequestMapping("/api/links")
public class LinksController {

    private final LinkService linkService;

    public LinksController(LinkService linkService) {
        this.linkService = linkService;
    }

    @PostMapping
    public ResponseEntity<ResponseDto> createLink(@RequestBody LinkDto linkDto, HttpServletRequest request) {
        Link savedLink = linkService.createLink(linkDto);
        ResponseDto responseDto = DtoMapper.toDto(savedLink);
        
        String location = request.getRequestURL().toString() + "/" + savedLink.getId();
        HttpHeaders headers = new HttpHeaders();
        headers.add("Location", location);
        
        return new ResponseEntity<>(responseDto, headers, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDto> getLink(@PathVariable String id) {
        try {
            Link link = linkService.getLink(id);
            ResponseDto responseDto = DtoMapper.toDto(link);
            return ResponseEntity.ok(responseDto);
        } catch (LinkNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> updateLink(@PathVariable String id, @RequestBody Link updatedLink) {
        try {
            linkService.updateLink(id, updatedLink);
            return ResponseEntity.noContent().build();
        } catch (LinkNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (InvalidPasswordException e) {
            HttpHeaders headers = new HttpHeaders();
            headers.add("reason", "wrong password");
            return new ResponseEntity<>(headers, HttpStatus.FORBIDDEN);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLink(@PathVariable String id, @RequestHeader(value = "pass", required = false) String password) {
        try {
            linkService.deleteLink(id, password);
            return ResponseEntity.noContent().build();
        } catch (LinkNotFoundException e) {
            return ResponseEntity.noContent().build();
        } catch (InvalidPasswordException e) {
            HttpHeaders headers = new HttpHeaders();
            headers.add("reason", "wrong password");
            return new ResponseEntity<>(headers, HttpStatus.FORBIDDEN);
        }
    }
}
