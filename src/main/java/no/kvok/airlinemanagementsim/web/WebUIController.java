package no.kvok.airlinemanagementsim.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebUIController {

    @GetMapping("/home")
    public String getHome(){
        return "home";
    }

    @GetMapping("/dash")
    public String getDash(Model model){
        return "dash";
    }
}
