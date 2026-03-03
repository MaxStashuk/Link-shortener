package pl.edu.pja.tpo10.services;

import org.springframework.stereotype.Service;
import pl.edu.pja.tpo10.config.AppConfig;
import pl.edu.pja.tpo10.exceptions.InvalidPasswordException;
import pl.edu.pja.tpo10.exceptions.InvalidUrlException;
import pl.edu.pja.tpo10.exceptions.LinkNotFoundException;
import pl.edu.pja.tpo10.models.Link;
import pl.edu.pja.tpo10.models.LinkDto;
import pl.edu.pja.tpo10.repositories.LinkRepository;
import pl.edu.pja.tpo10.validation.LinkValidator;

import java.net.URI;
import java.net.URISyntaxException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Objects;

@Service
public class LinkService {

    private final LinkRepository linkRepository;
    private final AppConfig appConfig;
    private final SecureRandom secureRandom;
    private final LinkValidator linkValidator;

    public LinkService(LinkRepository linkRepository, AppConfig appConfig, LinkValidator linkValidator) {
        this.linkRepository = linkRepository;
        this.appConfig = appConfig;
        this.secureRandom = new SecureRandom();
        this.linkValidator = linkValidator;
    }

    private void validateUrl(String url) {
        if (url == null || url.trim().isEmpty()) {
            throw new InvalidUrlException("URL cannot be empty");
        }

        String sanitizedUrl = url.trim();
        if (!sanitizedUrl.matches("^https?://.*")) {
            sanitizedUrl = "http://" + sanitizedUrl;
        }

        try {
            new URI(sanitizedUrl);
        } catch (URISyntaxException e) {
            throw new InvalidUrlException("Invalid URL format: " + e.getMessage());
        }
    }

    private String createRedirectUrl(String id) {
        return appConfig.getBaseUrl() + "/r/" + id;
    }

    public Link createLink(LinkDto linkDto) {
        var validationResult = linkValidator.validateLinkDto(linkDto);
        if (validationResult.hasErrors()) {
            throw new InvalidUrlException(String.join(", ", validationResult.getErrors()));
        }

        Link link = DtoMapper.toLink(linkDto);
        link.setId(generateId());
        link.setRedirectUrl(createRedirectUrl(link.getId()));
        link.setVisits(0);
        return linkRepository.save(link);
    }

    public Link getLink(String id) {
        return linkRepository.findById(id)
                .orElseThrow(() -> new LinkNotFoundException(id));
    }

    public void incrementVisits(String id) {
        Link link = getLink(id);
        link.setVisits(link.getVisits() + 1);
        linkRepository.save(link);
    }

    public Link updateLink(String id, Link link) {
        var validationResult = linkValidator.validateLink(link);
        if (validationResult.hasErrors()) {
            throw new InvalidUrlException(String.join(", ", validationResult.getErrors()));
        }

        Link existingLink = getLink(id);
        
        if (existingLink.getPassword() != null && !existingLink.getPassword().equals(link.getPassword())) {
            throw new InvalidPasswordException();
        }
        
        existingLink.setName(link.getName());
        existingLink.setTargetUrl(link.getTargetUrl());
        return linkRepository.save(existingLink);
    }

    public void deleteLink(String id, String password) {
        Link link = getLink(id);

        if (link.getPassword() == null) {
            throw new InvalidPasswordException();
        }

        if (password == null || !Objects.equals(link.getPassword(), password)) {
            throw new InvalidPasswordException();
        }

        linkRepository.deleteById(id);
    }

    private String generateId() {
        byte[] randomBytes = new byte[7];
        secureRandom.nextBytes(randomBytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
    }
}
