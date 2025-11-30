package net.thevpc.gaming.atom.examples.kombla.main.server.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIClientService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.engine.AppConfig;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Map;

public class RMIMainServerDAO implements MainServerDAO {

    private RMIServiceImpl rmiService;

    @Override
    public void start(MainServerDAOListener listener, AppConfig properties) {
        try {
            // Création du service RMI
            rmiService = new RMIServiceImpl(listener);

            // Export de l'objet pour RMI
            RMIServiceImpl stub = (RMIServiceImpl) UnicastRemoteObject.exportObject(rmiService, 0);

            // Création / récupération du registry RMI
            Registry registry;
            try {
                registry = LocateRegistry.createRegistry(properties.getServerPort());
            } catch (Exception e) {
                registry = LocateRegistry.getRegistry(properties.getServerPort());
            }

            // Bind du service dans le registry
            registry.rebind("KomblaServer", stub);

            System.out.println("RMI Server started on port " + properties.getServerPort());

        } catch (Exception e) {
            System.err.println("Erreur lors du démarrage du serveur RMI : " + e.getMessage());
        }
    }

    @Override
    public void sendModelChanged(DynamicGameModel dynamicGameModel) throws RemoteException {
        Map<Integer, RMIClientService> currentPlayers = rmiService.getPlayerMap();

        for (Map.Entry<Integer, RMIClientService> entry : currentPlayers.entrySet()) {
            try {
                RMIClientService client = entry.getValue();
                client.sendModelChanged(dynamicGameModel);
            } catch (RemoteException e) {
                System.err.println("Erreur envoi modèle au client " + entry.getKey() + ": " + e.getMessage());
            }
        }
    }

    public RMIServiceImpl getRmiService() {
        return rmiService;
    }
}
