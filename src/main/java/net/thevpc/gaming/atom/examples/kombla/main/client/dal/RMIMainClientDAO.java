package net.thevpc.gaming.atom.examples.kombla.main.client.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIClientService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIServerService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.engine.AppConfig;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIMainClientDAO implements MainClientDAO {

    private MainClientDAOListener listener;
    private RMIServerService server;
    private RMIClientService client;
    private int playerId;
    private StartGameInfo startInfo;

    @Override
    public void start(MainClientDAOListener listener, AppConfig properties) {
        this.listener = listener;
    }

    @Override
    public StartGameInfo connect() {
        try {
            client = new RMIClientImpl(listener);
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            server = (RMIServerService) registry.lookup("GameServer");
            startInfo = server.connect("Player", client);
            playerId = startInfo.getPlayerId();

            System.out.println("Connecté au serveur RMI avec playerId = " + playerId);
            return startInfo;

        } catch (Exception e) {
            System.err.println("Erreur lors de la connexion au serveur RMI : " + e.getMessage());
            return null;
        }
    }


    @Override
    public void sendMoveLeft() {
        try {
            if (server != null) server.moveLeft(playerId);
        } catch (Exception e) {
            System.err.println("Erreur envoi commande LEFT : " + e.getMessage());
        }
    }

    @Override
    public void sendMoveRight() {
        try {
            if (server != null) server.moveRight(playerId);
        } catch (Exception e) {
            System.err.println("Erreur envoi commande RIGHT : " + e.getMessage());
        }
    }

    @Override
    public void sendMoveUp() {
        try {
            if (server != null) server.moveUp(playerId);
        } catch (Exception e) {
            System.err.println("Erreur envoi commande UP : " + e.getMessage());
        }
    }

    @Override
    public void sendMoveDown() {
        try {
            if (server != null) server.moveDown(playerId);
        } catch (Exception e) {
            System.err.println("Erreur envoi commande DOWN : " + e.getMessage());
        }
    }

    @Override
    public void sendFire() {
        try {
            if (server != null) server.fire(playerId);
        } catch (Exception e) {
            System.err.println("Erreur envoi commande FIRE : " + e.getMessage());
        }
    }


}
