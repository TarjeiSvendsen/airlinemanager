package no.kvok.airlinemanagementsim.world.multiplayer.player;


import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class PlayerDetailsService implements UserDetailsService {

    private final PlayerRepository repository;

    public PlayerDetailsService(PlayerRepository repository) {
        this.repository = repository;
    }

    @Override
    public @NonNull UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        Player player = repository.findPlayerByUsername(username);
        return new User(player.getUsername(),player.getPasswordHashed(),player.getRoles());
    }
}
