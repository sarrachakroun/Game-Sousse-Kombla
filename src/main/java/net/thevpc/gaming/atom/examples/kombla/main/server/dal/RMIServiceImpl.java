package net.thevpc.gaming.atom.examples.kombla.main.server.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIClientService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIServerService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;

public class RMIServiceImpl extends UnicastRemoteObject implements RMIServerService {
    private final MainServerDAOListener listener;
    private final Map<Integer, RMIClientService> playerMap = new HashMap<>();

    public RMIServiceImpl(MainServerDAOListener listener) throws RemoteException {
        super(); // Export RMI
        this.listener = listener;
    }



    @Override
    public StartGameInfo connect(String playerName, RMIClientService client) throws RemoteException {
        StartGameInfo info = listener.onReceivePlayerJoined(playerName);
        playerMap.put(info.getPlayerId(), client);
        System.out.println("Joueur " + playerName + " (ID: " + info.getPlayerId() + ") connecté");
        return info;
    }

    @Override
    public StartGameInfo moveRight(int playerId) throws RemoteException {
        listener.onReceiveMoveRight(playerId);
        return null;
    }

    @Override
    public StartGameInfo moveLeft(int playerId) throws RemoteException {
        listener.onReceiveMoveLeft(playerId);
        return null;
    }

    @Override
    public StartGameInfo moveUp(int playerId) throws RemoteException {
        listener.onReceiveMoveUp(playerId);
        return null;
    }

    @Override
    public StartGameInfo moveDown(int playerId) throws RemoteException {
        listener.onReceiveMoveDown(playerId);
        return null;
    }

    @Override
    public StartGameInfo fire(int playerId) throws RemoteException {
        listener.onReceiveReleaseBomb(playerId);
        return null;
    }
    public Map<Integer, RMIClientService> getPlayerMap() {
        return playerMap;
    }
}
