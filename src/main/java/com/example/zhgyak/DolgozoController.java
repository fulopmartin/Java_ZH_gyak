package com.example.zhgyak;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DolgozoController {

    private final DolgozoRepository repository;

    public DolgozoController(DolgozoRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String listDolgozok(Model model) {
        model.addAttribute("dolgozok", repository.findAll());
        return "index";
    }


    @GetMapping("/uj")
    public String showUjForm(Model model) {
        model.addAttribute("dolgozo", new Dolgozo());
        return "uj";
    }

    @PostMapping("/uj")
    public String createDolgozo(@ModelAttribute Dolgozo dolgozo) {
        repository.save(dolgozo);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Dolgozo dolgozo = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Érvénytelen ID: " + id));
        model.addAttribute("dolgozo", dolgozo);
        return "edit";
    }

    @PostMapping("/edit/{id}")
    public String updateDolgozo(@PathVariable Long id, @ModelAttribute Dolgozo dolgozo) {
        dolgozo.setId(id);
        repository.save(dolgozo);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteDolgozo(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}