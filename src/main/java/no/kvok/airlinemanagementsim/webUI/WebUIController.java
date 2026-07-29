package no.kvok.airlinemanagementsim.webUI;

import jakarta.servlet.http.HttpSession;
import no.kvok.airlinemanagementsim.world.multiplayer.player.PlayerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class WebUIController {

    private final PlayerService playerService;

    public WebUIController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping("/")
    String homeRedirect(){
        return "redirect:/home";
    }

    @GetMapping({"/home"})
    String getHome(Model model){
        return "home";
    }
    @GetMapping("/dash")
    String getDash(Model model, HttpSession session){
        model.addAttribute("name","Goyslop");
        return "dash";
    }

    @GetMapping("/login")
    String getLogin(){
        return "auth/login";
    }


    @GetMapping("/signup")
    String getSignup(){
        return "auth/signup";
    }

    @PostMapping("/signupData")
    String postSignup(PlayerDTO dto){
        playerService.registerNewUser(dto);
        return "redirect:/login";
    }


    @GetMapping("/fleet")
    String getFleetOverview(Model model, HttpSession session){
        return "fleet/fleet-overview";
    }

    public record PlayerDTO(String username,String password,String email){}

}
