package net.thevpc.gaming.atom.examples.kombla.main.shared.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RMIServerService extends Remote {

    StartGameInfo connect(String playerName, RMIClientService client) throws RemoteException;

    StartGameInfo moveRight(int playerId) throws RemoteException;

    StartGameInfo  moveLeft(int playerId) throws RemoteException;

    StartGameInfo  moveUp(int playerId) throws RemoteException;

    StartGameInfo moveDown(int playerId) throws RemoteException;

    StartGameInfo fire(int playerId) throws RemoteException;


}
