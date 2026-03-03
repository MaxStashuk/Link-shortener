package pl.edu.pja.tpo10.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pl.edu.pja.tpo10.models.Link;
import pl.edu.pja.tpo10.models.LinkDto;
import pl.edu.pja.tpo10.services.LinkService;
import pl.edu.pja.tpo10.validation.LinkValidator;
import pl.edu.pja.tpo10.validation.ValidationResult;

@Controller
public class ViewController {

    private final LinkService linkService;
    private final LinkValidator linkValidator;

    public ViewController(LinkService linkService, LinkValidator linkValidator) {
        this.linkService = linkService;
        this.linkValidator = linkValidator;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("linkDto", new LinkDto());
        return "create";
    }

    @PostMapping("/create")
    public String createLink(@ModelAttribute("linkDto") LinkDto linkDto, Model model) {
        ValidationResult validationResult = linkValidator.validateLinkDto(linkDto);
        
        if (validationResult.hasErrors()) {
            model.addAttribute("errors", validationResult.getErrors());
            return "create";
        }

        try {
            Link link = linkService.createLink(linkDto);
            return "redirect:/view/" + link.getId();
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "create";
        }
    }

    @GetMapping("/view/{id}")
    public String viewLink(@PathVariable String id, Model model) {
        try {
            Link link = linkService.getLink(id);
            model.addAttribute("link", link);
            return "view";
        } catch (Exception e) {
            model.addAttribute("error", "Link not found");
            return "error";
        }
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable String id, Model model) {
        try {
            Link link = linkService.getLink(id);
            model.addAttribute("link", link);
            return "edit";
        } catch (Exception e) {
            model.addAttribute("error", "Link not found");
            return "error";
        }
    }

    @PostMapping("/edit/{id}")
    public String editLink(@PathVariable String id, @ModelAttribute Link link, Model model) {
        ValidationResult validationResult = linkValidator.validateLink(link);
        
        if (validationResult.hasErrors()) {
            model.addAttribute("errors", validationResult.getErrors());
            return "edit";
        }

        try {
            linkService.updateLink(id, link);
            return "redirect:/view/" + id;
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "edit";
        }
    }
} 