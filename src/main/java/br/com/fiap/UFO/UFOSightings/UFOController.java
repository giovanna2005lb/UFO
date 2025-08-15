package br.com.fiap.UFO.UFOSightings;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ufo")
public class UFOController {
    private final UFOService ufoService;

    public UFOController(UFOService taskService) {
        this.ufoService = taskService;
    }

    @GetMapping
    public String index(Model model){
        model.addAttribute("ufos", ufoService.getAllUFOs());
        return "index";
    }

    @GetMapping("/form")
    public String form(){
        return "form";
    }

    @PostMapping("/form")
    public String create(UFO ufo, RedirectAttributes redirect){ // TODO DTO
        ufoService.save(ufo);
        redirect.addFlashAttribute("message", "UFO criada com sucesso!");
        return "redirect:/ufo";
    }
}
