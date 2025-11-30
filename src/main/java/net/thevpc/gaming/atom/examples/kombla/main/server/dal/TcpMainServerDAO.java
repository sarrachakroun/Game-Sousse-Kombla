/*

package net.thevpc.gaming.atom.examples.kombla.main.server.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.ProtocolConstants;
import net.thevpc.gaming.atom.examples.kombla.main.shared.engine.AppConfig;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;
import net.thevpc.gaming.atom.model.Player;
import net.thevpc.gaming.atom.model.Sprite;
import net.thevpc.gaming.atom.model.Point;

import java.io.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class TcpMainServerDAO implements MainServerDAO{
    MainServerDAOListener listener;
    AppConfig appConfig;
    boolean running = false;

    public static class ClientSession {
        public int playerId;
        public Socket socket;
        public DataInputStream in;
        public DataOutputStream out;
    }

    Map<Integer, ClientSession> playerToSocketMap = new HashMap<>();

    @Override
    public void start(MainServerDAOListener listener, AppConfig properties) throws IOException {
        this.appConfig = properties;
        this.listener = listener;
        int port = appConfig.getServerPort();

        new Thread(() -> {
            ServerSocket s = null;
            try {
                s = new ServerSocket(port);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            running = true;
            while (running) {
                ServerSocket finalS = s;
                new Thread(() -> {
                    Socket clientSocket = null;
                    try {
                        clientSocket = finalS.accept();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    ClientSession cs = new ClientSession();
                    cs.socket = clientSocket;
                    try {
                        cs.in = new DataInputStream(clientSocket.getInputStream());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    try {
                        cs.out = new DataOutputStream(clientSocket.getOutputStream());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    String n;
                    try {
                        n = cs.in.readUTF();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    StartGameInfo i = listener.onReceivePlayerJoined(n);
                    cs.playerId = i.getPlayerId();
                    try {
                        writeStartGameInfo(i, cs);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    playerToSocketMap.put(cs.playerId, cs);

                    while (true) {
                        traiterReq(cs);
                    }
                }).start();

            }

        }).start();
    }

    public void writeStartGameInfo(StartGameInfo i, ClientSession cs) throws IOException {
        cs.out.writeInt(i.getPlayerId());
        cs.out.writeInt(i.getMaze().length);
        cs.out.writeInt(i.getMaze()[0].length);
        for (int j = 0; j < i.getMaze().length; j++) {
            for (int k = 0; k < i.getMaze()[j].length; k++) {
                cs.out.writeInt(j);
            }

        }
    }

    public void traiterReq(ClientSession cs) {
        try {
            int command = cs.in.readInt();

            switch (command) {
                case ProtocolConstants.CONNECT:
                    String playerName = cs.in.readUTF();
                    StartGameInfo startInfo = listener.onReceivePlayerJoined(playerName);
                    cs.playerId = startInfo.getPlayerId();
                    writeStartGameInfo(startInfo, cs);
                    playerToSocketMap.put(cs.playerId, cs);
                    break;
                case ProtocolConstants.LEFT:
                    listener.onReceiveMoveLeft(cs.playerId);
                    break;
                case ProtocolConstants.RIGHT:
                    listener.onReceiveMoveRight(cs.playerId);
                    break;
                case ProtocolConstants.UP:
                    listener.onReceiveMoveUp(cs.playerId);
                    break;
                case ProtocolConstants.DOWN:
                    listener.onReceiveMoveDown(cs.playerId);
                    break;
                case ProtocolConstants.FIRE:
                    listener.onReceiveReleaseBomb(cs.playerId);
                    break;
                default:
                    System.err.println("Commande inconnue: ");
            }
        } catch (IOException e) {
            System.err.println("Client déconnecté: ");
            playerToSocketMap.remove(cs.playerId);
            Thread.currentThread().interrupt();
        }
    }

    private void writePlayer(Player player, DataOutputStream out) throws IOException {
        out.writeInt(player.getId());
        out.writeUTF(player.getName() != null ? player.getName() : "");

        Map<String, Object> properties = player.getProperties();
        out.writeInt(properties.size());
        for (Map.Entry<String, Object> entry : properties.entrySet()) {
            out.writeUTF(entry.getKey());
            Object value = entry.getValue();
            out.writeUTF(value != null ? value.toString() : "");
        }
    }

    private void writeSprite(Sprite sprite, DataOutputStream out) throws IOException {
        out.writeInt(sprite.getId());
        String kind = sprite.getKind();
        out.writeInt(Integer.parseInt(kind));
        out.writeUTF(sprite.getName() != null ? sprite.getName() : "");
        out.writeDouble(sprite.getLocation().getX());
        out.writeDouble(sprite.getLocation().getY());
        out.writeDouble(sprite.getDirection());
        out.writeInt(sprite.getPlayerId());

        Map<String, Object> properties = sprite.getProperties();
        out.writeInt(properties.size());
        for (Map.Entry<String, Object> entry : properties.entrySet()) {
            out.writeUTF(entry.getKey());
            Object value = entry.getValue();
            out.writeUTF(value != null ? value.toString() : "");
        }
    }

    @Override
    public void sendModelChanged(DynamicGameModel dynamicGameModel) {
        for (ClientSession cs : playerToSocketMap.values()) {
            try {
                cs.out.writeLong(dynamicGameModel.getFrame());

                List<Player> players = dynamicGameModel.getPlayers();
                cs.out.writeInt(players.size());
                for (Player player : players) {
                    writePlayer(player, cs.out);
                }

                List<Sprite> sprites = dynamicGameModel.getSprites();
                cs.out.writeInt(sprites.size());
                for (Sprite sprite : sprites) {
                    writeSprite(sprite, cs.out);
                }
                cs.out.flush();

            } catch (IOException e) {
                System.err.println("Erreur envoi modèle au client ");
            }
        }
    }

    public void stop() {
        running = false;
        for (ClientSession cs : playerToSocketMap.values()) {
            try {
                cs.socket.close();
            } catch (IOException e) {
                System.err.println("Erreur fermeture socket: " );
            }
        }
        playerToSocketMap.clear();
    }


}
*/