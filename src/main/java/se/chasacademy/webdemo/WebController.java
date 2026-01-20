package se.chasacademy.webdemo;

import org.springframework.web.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    @GetMapping("/")
    public String startPage(Model model) {
        model.addAttribute("meddelande", "Hej från serversidan!");
        return "index";
    }
}