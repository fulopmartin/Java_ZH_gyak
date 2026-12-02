package com.example.zhgyak;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
@Controller
public class FormController {
    private static final List<String> CITIES = List.of("Budapest", "Berlin", "Madrid", "London");
    private static final List<String> LANGUAGES = List.of("English","German","French");

    @GetMapping("/urlap")
    public String showForm(Model model){
        FormData formData = new FormData();
        formData.setGender("Male");
        formData.setCity("Madrid");
        model.addAttribute("formData", formData);
        model.addAttribute("languages", LANGUAGES);
        model.addAttribute("cities", CITIES);
        return "urlap";
    }

    @PostMapping("/process")
    public String processForm(@ModelAttribute("formData") FormData formData, Model model){
        model.addAttribute("formData", formData);
        return "process";
    }
}

