package no.kvok.airlinemanagementsim.world.multiplayer.player;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayerRepository extends MongoRepository<Player,String> {

    Player findPlayerByUsername(String username);
}
