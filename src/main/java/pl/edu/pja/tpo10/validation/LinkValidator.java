package pl.edu.pja.tpo10.validation;

import org.springframework.stereotype.Service;
import pl.edu.pja.tpo10.models.Link;
import pl.edu.pja.tpo10.models.LinkDto;

import java.net.MalformedURLException;
import java.net.URL;

@Service
public class LinkValidator {
    
    public ValidationResult validateLink(Link link) {
        ValidationResult result = new ValidationResult();
        validateName(link.getName(), result);
        validateUrl(link.getTargetUrl(), result);
        return result;
    }
    
    public ValidationResult validateLinkDto(LinkDto linkDto) {
        ValidationResult result = new ValidationResult();
        validateName(linkDto.getName(), result);
        validateUrl(linkDto.getTargetUrl(), result);
        return result;
    }
    
    private void validateName(String name, ValidationResult result) {
        if (name == null || name.trim().isEmpty()) {
            result.addError("Name is required");
            return;
        }
        
        if (name.length() < 5 || name.length() > 20) {
            result.addError("Name must be between 5 and 20 characters");
        }
    }
    
    private void validateUrl(String url, ValidationResult result) {
        if (url == null || url.trim().isEmpty()) {
            result.addError("URL is required");
            return;
        }
        
        try {
            URL parsedUrl = new URL(url);
            if (!parsedUrl.getProtocol().equals("https")) {
                result.addError("URL must use HTTPS protocol");
            }
        } catch (MalformedURLException e) {
            result.addError("Invalid URL format");
        }
    }
} 