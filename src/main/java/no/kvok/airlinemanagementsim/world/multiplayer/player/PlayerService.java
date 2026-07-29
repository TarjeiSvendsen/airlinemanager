package no.kvok.airlinemanagementsim.world.multiplayer.player;

import no.kvok.airlinemanagementsim.webUI.WebUIController;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PlayerService{

    private final PlayerRepository repository;
    private final BCryptPasswordEncoder passwordEncoder;

    public PlayerService(PlayerRepository repository) {
        this.repository = repository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public Player findPlayerByUsername(String username){
      return repository.findPlayerByUsername(username);
    }

    public Player registerNewUser(WebUIController.PlayerDTO dto){
        return repository.save(new Player(dto,passwordEncoder));
    }

}
