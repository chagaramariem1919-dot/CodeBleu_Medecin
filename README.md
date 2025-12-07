#  CodeBleu_Medecin - Client Médecin

##  Description
Application client pour les médecins permettant de recevoir des notifications en temps réel des urgences déclarées. Utilise RMI Callback pour recevoir les alertes push du serveur.

##  Rôle Principal
- **Réception d'alertes** : Notifications instantanées des urgences
- **Interface de monitoring** : Visualisation des urgences en cours
- **Système de callback** : Communication asynchrone avec le serveur

##  Fonctionnalités
1. **Notifications push** : Alertes instantanées lors d'une urgence
2. **Popup d'urgence** : Affichage des détails critiques
3. **Historique** : Visualisation des urgences récentes
4. **Statut en ligne** : Indication de connexion au serveur

##  Lancement
```bash
# 1. S'assurer que le serveur RMI est démarré
# 2. Compiler le client
javac -cp . src/rmi/*.java model/*.java ui/*.java

# 3. Démarrer l'application
java -cp . ui.MedecinMainUI
