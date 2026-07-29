package no.kvok.airlinemanagementsim.world.multiplayer.player;

import no.kvok.airlinemanagementsim.webUI.WebUIController;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Player implements Serializable{

    @Id
    private String id;
    private String username;
    private String email;
    private String passwordHashed;
    private List<String> lobbyMembership;
    private List<UserRole> roles;


    public Player(){

    }

    public Player(WebUIController.PlayerDTO dto,BCryptPasswordEncoder encoder){
        this.username = dto.username();
        this.passwordHashed = encoder.encode(dto.password());
        this.email = dto.email();
        this.roles = List.of(new UserRole("USER"));
    }

    public Player(String id, String username, String email, String passwordHashed, List<String> lobbyMembership, List<UserRole> roles) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHashed = passwordHashed;
        this.lobbyMembership = lobbyMembership;
        this.roles = roles;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHashed() {
        return passwordHashed;
    }

    public void setPasswordHashed(String passwordHashed) {
        this.passwordHashed = passwordHashed;
    }

    public List<String> getLobbyMembership() {
        return lobbyMembership;
    }

    public void setLobbyMembership(List<String> lobbyMembership) {
        this.lobbyMembership = lobbyMembership;
    }

    public List<UserRole> getRoles() {
        return roles;
    }

    public void setRoles(List<UserRole> roles) {
        this.roles = roles;
    }

    public record UserRole(String role) implements GrantedAuthority, Serializable {
        @Override
        public @Nullable String getAuthority() {
            return role;
        }
    }

}
