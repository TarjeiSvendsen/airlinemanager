package no.kvok.airlinemanagementsim.auth;

import no.kvok.airlinemanagementsim.world.multiplayer.player.PlayerService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final PlayerService playerService;

    public AuthController(PlayerService playerService) {
        this.playerService = playerService;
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
        if (playerService.findPlayerByUsername(dto.username) != null){
            return "redirect:/signup?error";
        }
        else{
            playerService.registerNewUser(dto);
            return "redirect:/login";
        }
    }


    public record PlayerDTO(String username,String password,String email){}

}
