import java.util.*;

interface Player {
    void joinGame();

    void leaveGame();

    void sendMessage(String message);

    void receiveMessage(String message);

    String getPlayerType();
}

abstract class AbstractPlayer implements Player {
    protected String name;
    protected GameLobby lobby;

    public AbstractPlayer(String name, GameLobby lobby) {
        this.name = name;
        this.lobby = lobby;
    }

    @Override
    public void sendMessage(String message) {
        lobby.sendMessage(message, this);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.printf("[%s] received: \"%s\"\n", this.name, message);
    }

    public abstract String getPlayerType();
}

class HumanPlayer extends AbstractPlayer {

    public HumanPlayer(String name, GameLobby lobby) {
        super(name, lobby);
    }

    @Override
    public void joinGame() {
        lobby.registerPlayer(this);
    }

    @Override
    public void leaveGame() {
        lobby.removePlayer(this);
    }

    @Override
    public String getPlayerType() {
        return "HumanPlayer";
    }

}

class AIPlayer extends AbstractPlayer {

    public AIPlayer(String name, GameLobby lobby) {
        super(name, lobby);
    }

        @Override
    public void joinGame() {
        lobby.registerPlayer(this);
    }

    @Override
    public void leaveGame() {
        lobby.removePlayer(this);
    }

    @Override
    public String getPlayerType() {
        return "AIPlayer";
    }
}

class Spectator extends AbstractPlayer {

    public Spectator(String name, GameLobby lobby) {
        super(name, lobby);
    }

    @Override
    public void joinGame() {
        lobby.registerPlayer(this);
    }

    @Override
    public void leaveGame() {
        lobby.removePlayer(this);
    }

    @Override
    public String getPlayerType() {
        return "Spectator";
    }

}


public class GameLobby {
    HashSet<Player> players = new HashSet<>();

    void registerPlayer(Player player) {
        players.add(player);
        System.out.printf("[GameLobby] %s %s has joined the lobby.\n", player.getPlayerType(), ((AbstractPlayer) player).name);

    }

    void removePlayer(Player player) {
        players.remove(player);
        System.out.printf("[GameLobby] %s %s has left the lobby.\n", player.getPlayerType(), ((AbstractPlayer) player).name);
    }

    void sendMessage(String message, Player sender) {
        if (sender.getPlayerType() == "Spectator") {
            System.out.printf("[GameLobby] Spectators cannot send messages.\n");
        }

        else {
            System.out.printf("[%s] sends: \"%s\"\n", ((AbstractPlayer) sender).name, message);
            System.out.printf("[GameLobby] Message from %s: \"%s\"\n", ((AbstractPlayer) sender).name, message);
            for (Player player : players) {
                if (((AbstractPlayer) player).name != ((AbstractPlayer) sender).name) {
                    player.receiveMessage(message);
                }
            }
        }
    }

    void startMatch() {
        int count = 0;
        String output = "";
        for (Player player : players) {
            if (player.getPlayerType() != "Spectator"){
                count += 1;
                output += ((AbstractPlayer) player).name + ", ";
            }
        }
        if (2 <= count) {
            System.out.printf("[GameLobby] Starting game with players: %s\n", output.substring(0, output.length() - 2));
        }

        else {
            System.out.printf("[GameLobby] Not enough players to start a match.\n");
        }
    }
}
