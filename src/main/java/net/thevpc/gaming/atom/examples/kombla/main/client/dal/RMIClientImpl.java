package net.thevpc.gaming.atom.examples.kombla.main.client.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIClientService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class RMIClientImpl extends UnicastRemoteObject implements RMIClientService {
    private DynamicGameModel model;
    private final MainClientDAOListener listener;

    public RMIClientImpl(MainClientDAOListener listener) throws RemoteException {
        super();
        this.listener = listener;
    }

    @Override
    public void sendModelChanged(DynamicGameModel dynamicGameModel) throws RemoteException {
        this.model = dynamicGameModel;
        System.out.println("Modèle reçu du serveur pour la frame : " + dynamicGameModel.getFrame());

        if(listener != null){
            listener.onModelChanged(dynamicGameModel);
        }
    }

    public DynamicGameModel getLatestModel() {
        return model;
    }
}
