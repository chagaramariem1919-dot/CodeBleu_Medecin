package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import javax.swing.SwingUtilities;
import model.UrgenceModel;

public class RMIClient extends UnicastRemoteObject implements CallbackMedecin {

    private MedecinListener listener;

    public RMIClient(MedecinListener listener) throws RemoteException {
        this.listener = listener;
    }

    public void startClient() {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            CallbackManagerInterface server = (CallbackManagerInterface) registry.lookup("CallbackManager");
            server.registerMedecin(this);
            System.out.println("Médecin enregistré pour recevoir les urgences...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ⚠️ Nouvelle urgence reçue
    @Override
    public void onNouvelleUrgence(long id, String type, String chambre, String declarant) throws RemoteException {
        UrgenceModel urgence = new UrgenceModel(id, type, chambre, declarant);
        SwingUtilities.invokeLater(() -> listener.onNouvelleUrgence(urgence));
    }

    // ⚠️ Une urgence a été prise en charge par un autre médecin
    @Override
    public void onUrgencePriseEnCharge(long id, String medecin) throws RemoteException {
        SwingUtilities.invokeLater(() -> listener.onUrgencePriseEnCharge(id, medecin));
    }

    // Interface pour les callbacks dans l'UI
    public interface MedecinListener {
        void onNouvelleUrgence(UrgenceModel urgence);
        void onUrgencePriseEnCharge(long id, String medecin);
    }
}
