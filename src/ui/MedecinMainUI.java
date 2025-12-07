package ui;

import javax.swing.*;
import java.awt.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import model.UrgenceModel;
import rmi.RMIClient;
import rmi.CallbackManagerInterface;

public class MedecinMainUI implements RMIClient.MedecinListener {

    private DefaultListModel<UrgenceModel> listModel;
    private JList<UrgenceModel> urgenceList;
    private JFrame frame;
    private RMIClient rmiClient;
    private CallbackManagerInterface server; // référence serveur pour notifier prise en charge

    public MedecinMainUI() {
        frame = new JFrame("Dashboard Médecin - Code BLEU");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        listModel = new DefaultListModel<>();
        urgenceList = new JList<>(listModel);
        frame.add(new JScrollPane(urgenceList), BorderLayout.CENTER);

        JButton prendreBtn = new JButton("Prendre en charge");
        prendreBtn.addActionListener(e -> prendreUrgence());
        frame.add(prendreBtn, BorderLayout.SOUTH);

        frame.setVisible(true);

        // Démarrer RMIClient
        try {
            rmiClient = new RMIClient(this);
            rmiClient.startClient();

            // récupérer la référence du serveur pour notifier prise en charge
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            server = (CallbackManagerInterface) registry.lookup("CallbackManager");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void prendreUrgence() {
        UrgenceModel selected = urgenceList.getSelectedValue();
        if (selected != null) {
            try {
                // Appel direct à la méthode publique du serveur
                server.prendreEnChargeUrgence(selected.getId(), "Dr. Dupont");
                listModel.removeElement(selected);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(frame, "Sélectionnez une urgence pour la prendre en charge !");
        }
    }


    @Override
    public void onNouvelleUrgence(UrgenceModel urgence) {
        listModel.addElement(urgence);
        NotificationPopup.show(urgence);
    }

    @Override
    public void onUrgencePriseEnCharge(long id, String medecin) {
        // Retirer de la liste si présente
        for (int i = 0; i < listModel.size(); i++) {
            if (listModel.get(i).getId() == id) {
                listModel.remove(i);
                break;
            }
        }
        NotificationPopup.showPriseEnCharge(id, medecin);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MedecinMainUI());
    }
}
