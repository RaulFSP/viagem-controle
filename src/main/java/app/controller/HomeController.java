package app.controller;

import app.dto.request.FormNome;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.LinkedList;
import java.util.List;

@Controller
@RequestMapping(value = "/")
public class HomeController {
    private final List<FormNome> nomes = new LinkedList<>();

    @GetMapping
    public String home(ModelMap model){
        model.put("nomes",nomes);
        model.putIfAbsent("formNome",new FormNome(""));
        return "pages/home";
    }

    @PostMapping
    public String handlePost(
            @ModelAttribute("formNome") FormNome formNome,
            RedirectAttributes redirectAttributes){
        if(formNome != null && formNome.nome() != null &&!formNome.nome().isEmpty()){

            nomes.add(formNome);
        }
        redirectAttributes.addFlashAttribute("formNome",formNome);
        return "redirect:/";
    }
}
