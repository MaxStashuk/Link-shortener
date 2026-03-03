package pl.edu.pja.tpo10.models;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LinkDto {
    @Size(min = 5, max = 20, message = "Name must be between 5 and 20 characters")
    private String name;

    @Pattern(regexp = "^https://.*$", message = "URL must be a valid HTTPS address")
    private String targetUrl;

    private String password;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTargetUrl() {
        return targetUrl;
    }

    public void setTargetUrl(String targetUrl) {
        this.targetUrl = targetUrl;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
