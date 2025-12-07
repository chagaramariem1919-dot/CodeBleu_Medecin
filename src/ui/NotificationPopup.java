package ui;

import javax.swing.*;
import model.UrgenceModel;

public class NotificationPopup {

    public static void show(UrgenceModel urgence) {
        String message = "⚠️ URGENCE CODE BLEU\n"
                + "Chambre: " + urgence.getChambre() + "\n"
                + "Type: " + urgence.getType() + "\n"
                + "Déclarée par: " + urgence.getDeclarant();

        JOptionPane.showMessageDialog(null, message, "Nouvelle Urgence", JOptionPane.WARNING_MESSAGE);
    }

    public static void showPriseEnCharge(long id, String medecin) {
        String message = "⚠️ Urgence #" + id + " prise en charge par le médecin : " + medecin;
        JOptionPane.showMessageDialog(null, message, "Urgence prise en charge", JOptionPane.INFORMATION_MESSAGE);
    }
}
