import java.util.*;

interface Player {
    void joinGame();

    void leaveGame();

    void sendMessage(String message);

    void receiveMessage(String message);

    String getName();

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
    @Override
    public String getName() {
        return this.name;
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

class AdminPlayer extends AbstractPlayer {
    public AdminPlayer(String name, GameLobby lobby) {
        super(name, lobby);
    }

    public void joinGame() {
        lobby.registerPlayer(this);
    }

    public void leaveGame() {
        lobby.removePlayer(this);
    }

    @Override
    public String getPlayerType() {
        return "AdminPlayer";
    }

    public void kickPlayer(String name) {
        lobby.kickPlayer(name, this);
    }
}


class GameLobby {
    LinkedHashSet<Player> players = new LinkedHashSet<>();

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
            if (player.getPlayerType() != "Spectator" && player.getPlayerType() != "AdminPlayer"){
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

    void kickPlayer(String name, AdminPlayer admin) {
        Player found = null;
        if (admin.getName().equals(name)) {
            System.out.printf("[GameLobby] Player %s not found.\n", name);
            return;
        }

        for (Player player : players) {
            if (player.getName().equals(name)) {
                System.out.printf("[GameLobby] Admin %s kicked %s %s from the lobby.\n", admin.getName(), player.getPlayerType(), player.getName());
                found = player;
            }

        }
        if (found == null) {
            System.out.printf("[GameLobby] Player %s not found.\n", name);
            return;
        }

        found.leaveGame();
    }
}

class PlayerFactory {
    public static Player createPlayer(String type, String name, GameLobby lobby) {
        switch (type.toLowerCase()) {
            case "human":
                return new HumanPlayer(name, lobby);
            case "ai":
                return new AIPlayer(name, lobby);
            case "spectator":
                return new Spectator(name, lobby);
            case "admin":
                return new AdminPlayer(name, lobby);
            default:
                throw new IllegalArgumentException("Unkown player type.");
            }
    }
}
