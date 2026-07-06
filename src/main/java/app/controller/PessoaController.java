package app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value = "/pessoas")
public class PessoaController {

    @GetMapping
    public String pessoas(ModelMap modelMap){
        return "pages/pessoas";
    }
}
